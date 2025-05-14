package seng201.team032.services;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import seng201.team032.models.Car;
import seng201.team032.models.Player;
import seng201.team032.models.Race;
import seng201.team032.models.Route;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;

import static seng201.team032.MakeCars.CARS_PATH;

/**
 * Controller responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceService {
    private static final int REFUEL_FACTOR = 50000;  // Every 50000m travelled will cause the car to spend an extra
    // minute refuelling
    private final ArrayList<Car> opponentChoices = new ArrayList<>();
    private final ArrayList<Car> carStandings = new ArrayList<>();
    private final ArrayList<Car> sortedCars = new ArrayList<>();
    private int position;
    private Race selectedRace;
    private boolean shouldPit = false;
    private int pitDuration = 0;
    private Car playerCar;
    private final Random rand = new Random();
    private Player player;
    private AnimationTimer timer;
    private long time;
    private Runnable onFinished;
    private Runnable onUpdate;

    public RaceService(Race race, Player player) {
        selectedRace = race;
        time = 0;
        timer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                if (l - time >= 1000000000) {
                    time = l;
                    mainLoop();
                }
            }
        };
        System.out.println("Race name: " + race.getName());
        System.out.println("Selected route: " + race.getSelectedRoute().getName());
        System.out.println("# Opponents: " + race.getEntries());
        System.out.println("Prize money: " + race.getPrizeMoney());
        populateOpponents();
        selectOpponents();
        playerCar = player.getActiveCar();
        playerCar.setSelectedRoute(selectedRace.getSelectedRoute());
        sortedCars.add(playerCar);
        playerCar.resetDistanceTravelled();
        playerCar.setRangeRemaining(playerCar.getMaxRange() * 1000);
        this.player = player;
        countdown();
        timer.start();
    }

    public void setOnUpdate(Runnable runnable) {
        onUpdate = runnable;
    }

    public void setOnFinished(Runnable runnable) {
        onFinished = runnable;
    }

    private void populateOpponents() {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = Car.readFromDisk(CARS_PATH + filename);
            opponentChoices.add(c);
        }
        opponentChoices.sort(Comparator.comparingInt(Car::getCost));
    }

    private void selectOpponents() {
        sortedCars.clear();
        int lowerBound, upperBound;
        upperBound = switch (selectedRace.getEntries()) {
            case 5 -> {
                lowerBound = 0;
                yield 1;
            }
            case 7 -> {
                lowerBound = 0;
                yield 2;
            }
            case 9 -> {
                lowerBound = 2;
                yield 3;
            }
            case 11 -> {
                lowerBound = 2;
                yield 4;
            }
            default -> {
                lowerBound = 4;
                yield 5;
            }
        };
        for (int i = 0; i < selectedRace.getEntries(); ++i) {
            try {
                Car opponent = (Car) opponentChoices.get(randInt(lowerBound, upperBound)).clone();
                sortedCars.add(opponent);
                opponent.setSelectedRoute(selectedRace.getRoutes()
                        .get(randInt(0, selectedRace.getRoutes().size() - 1)));
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    /**
     * Gets the cars that have finished the race in order
     * @return finished cars
     */
    public ArrayList<Car> getCarStandings() {
        return carStandings;
    }

    /**
     * Gets the cars that are still in the race in order
     * @return sorted cars
     */
    public ArrayList<Car> getSortedCars() {
        return sortedCars;
    }

    private void moveCars(ArrayList<Car> carsToRemove) {
        onUpdate.run();
        System.out.println("-----------------------------");
        for (Car c : sortedCars) {
            if (c == playerCar) {
                System.out.printf("%s (You): %.0fm / %.0fm (%.1f%%)\n", c.name, c.getTotalDistanceTravelled(),
                        c.getSelectedRoute().getDistance() * 1000, c.getRacePercentage());
                playerCar.move(playerCar.getSelectedRoute(), pitDuration--);
            } else {
                System.out.printf("%s: %.0fm / %.0fm (%.1f%%)\n", c.name, c.getTotalDistanceTravelled(),
                        c.getSelectedRoute().getDistance() * 1000, c.getRacePercentage());
                c.move(c.getSelectedRoute(), this::randDouble);
            }
            if (c.getTotalDistanceTravelled() >= c.getSelectedRoute().getDistance() * 1000) {
                carsToRemove.add(c);
                carStandings.add(c);
            }
        }
        for (Car c : carsToRemove) {
            sortedCars.remove(c);
        }
    }

    private void mainLoop() {
        ArrayList<Car> carsToRemove = new ArrayList<>();
        Route selected = selectedRace.getSelectedRoute();
        double closestFuelStop = getClosestFuelStop(playerCar.getSelectedRoute(),
                playerCar.getTotalDistanceTravelled()) * 1000;
        moveCars(carsToRemove);
        sortedCars.sort(Comparator.comparingDouble(Car::getRacePercentage).reversed());
        if (playerCar.getTotalDistanceTravelled() > closestFuelStop) {  // check if player crossed over a fuel stop
            if (shouldPit) {
                System.out.println("You decided to pit");
                double rangeToRefuel = playerCar.getMaxRange() * 1000 - playerCar.getRangeRemaining();
                pitDuration = (int) (rangeToRefuel / REFUEL_FACTOR) + 1; // ensure player pits for at least 1 minute
                playerCar.setRangeRemaining(playerCar.getMaxRange() * 1000);
                System.out.printf("Pitting for %d minutes\n", pitDuration);
            } else {
                System.out.println("You decided not to pit");
            }
        }
        if (playerCar.getTotalDistanceTravelled() >= selected.getDistance() * 1000) {
            carStandings.addAll(sortedCars);
            printStandings();
            DecimalFormat df = new DecimalFormat("$##,###");
            double prizeMoney = calculatePrizeMoney(selectedRace.getPrizeMoney(), position);
            System.out.printf("You earned %s for finishing at position %d\n", df.format(prizeMoney), position);
            player.addMoney(prizeMoney);
            stopRace();
        } else if (playerCar.getRangeRemaining() <= 0) {
            System.out.println("You ran out of fuel :(");
            stopRace();
        }
    }

    private void printStandings() {
        for (int i = 0; i < carStandings.size(); ++i) {
            String position = String.valueOf(i + 1);
            String suffix = switch (position.charAt(position.length() - 1)) {
                case '1':
                    yield "st";
                case '2':
                    yield "nd";
                case '3':
                    yield "rd";
                default:
                    yield "th";
            };
            if (position.length() == 2 && position.charAt(0) == '1') {  // 11th, 12th, 13th
                suffix = "th";
            }
            Car c = carStandings.get(i);
            System.out.printf("%s%s: %s\n", position, suffix,
                    c.name + (c == playerCar ? " (You)" : ""));
            if (c == playerCar) {
                this.position = i + 1;
            }
        }
    }

    private double calculatePrizeMoney(double prizePool, int position) {
        if (position <= 0) {
            throw new IllegalArgumentException("Position must be at least 1");
        }
        return prizePool * (1 / (double) position);
    }

    private double getClosestFuelStop(Route selected, double distanceTravelled) {
        double distanceTravelledKm = distanceTravelled / 1000;
        double closestStop = selected.getFuelStops().getLast();
        double minDistance = Double.MAX_VALUE;
        for (double stop : selected.getFuelStops()) {
            if (stop < distanceTravelledKm) {
                continue;
            }
            double distance = stop - distanceTravelledKm;
            if (distance < minDistance) {
                closestStop = stop;
                minDistance = distance;
            }
        }
        return closestStop;
    }

    private void countdown() {
        try {
            System.out.println("3...");
            Thread.sleep(1000);
            System.out.println("2...");
            Thread.sleep(1000);
            System.out.println("1...");
            Thread.sleep(1000);
            System.out.println("Go!");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void stopRace() {
        timer.stop();
        onFinished.run();
    }

    public void toggleShouldPit() {
        shouldPit = !shouldPit;
    }

    private int randInt(int low, int high) {
        return rand.nextInt((high - low) + 1) + low;
    }

    private double randDouble(double low, double high) {
        return rand.nextDouble((high - low) + 1) + low;
    }
}
