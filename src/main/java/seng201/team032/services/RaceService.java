package seng201.team032.services;

import javafx.animation.AnimationTimer;
import seng201.team032.gui.RaceController;
import seng201.team032.models.Car;
import seng201.team032.models.Player;
import seng201.team032.models.Race;
import seng201.team032.models.Route;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import static seng201.team032.MakeCars.CARS_PATH;

/**
 * Service responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceService {
    private static final int REFUEL_FACTOR = 50000;  // Every 50000m travelled will cause the car to spend an extra
    // minute refuelling
    private static final double TICK_NS = 1e9;
    private static final double WEATHER_EVENT_CHANCE = 0.1;
    private static final double STRANDED_TRAVELLER_CHANCE = 0.2;
    private final ArrayList<Car> opponentChoices = new ArrayList<>();
    private final ArrayList<Car> carStandings = new ArrayList<>();
    private final ArrayList<Car> sortedCars = new ArrayList<>();
    private final Random rand = new Random();
    private final Race selectedRace;
    private final Car playerCar;
    private final Player player;
    private final AnimationTimer timer;
    private final int randomDelay;
    private int position;
    private boolean shouldPit = false;
    private int pitDuration = 0;
    private long time;
    private int minutesElapsed = 0;
    private Runnable onFinished;
    private Runnable onUpdate;
    private BiConsumer<String, Consumer<Boolean>> onEvent;

    /**
     * Creates a new RaceService with the selected race and a reference to the player
     *
     * @param race   The selected race
     * @param player A reference to the player
     */
    public RaceService(Race race, Player player) {
        randomDelay = randInt(0, 30);
        selectedRace = race;
        time = 0;
        timer = new AnimationTimer() {
            @Override
            public void handle(long l) {
                if (l - time >= TICK_NS) {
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
//        countdown();
        timer.start();
    }

    /**
     * Sets the method to be called when an update is requested
     *
     * @param runnable The method to be run
     */
    public void setOnUpdate(Runnable runnable) {
        onUpdate = runnable;
    }

    /**
     * Sets the method to be called when a special event happens
     *
     * @param event The method to be run
     */
    public void setOnEvent(BiConsumer<String, Consumer<Boolean>> event) {
        onEvent = event;
    }

    /**
     * Sets the method to be called when the race has completed
     *
     * @param runnable The method to be run
     */
    public void setOnFinished(Runnable runnable) {
        onFinished = runnable;
    }

    /**
     * Reads cars from disk for future use
     */
    private void populateOpponents() {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = Car.readFromDisk(CARS_PATH + filename);
            opponentChoices.add(c);
        }
        opponentChoices.sort(Comparator.comparingInt(Car::getCost));
    }

    /**
     * Selects amount and type of opponents depending on selected race
     */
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
                opponent.setSelectedRoute(
                        selectedRace.getRoutes().get(randInt(0, selectedRace.getRoutes().size() - 1)));
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    /**
     * Gets the cars that have finished the race in order
     *
     * @return finished cars
     */
    public ArrayList<Car> getCarStandings() {
        return carStandings;
    }

    /**
     * Gets the cars that are still in the race in order
     *
     * @return sorted cars
     */
    public ArrayList<Car> getSortedCars() {
        return sortedCars;
    }

    public AnimationTimer getTimer() {
        return timer;
    }

    public int getMinutesElapsed() {
        return minutesElapsed;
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

    /**
     * Checks if the car should break down. Likelihood increases with route difficulty
     *
     * @return Whether the car should break down
     */
    private boolean checkBreakDownEvent() {
        boolean breakdownOccurred = false;
        for (int i = 0; i < selectedRace.getSelectedRoute().getDifficulty(); i++) {
            if (!breakdownCheck()) {
                breakdownOccurred = true;
                if (player.getMoney() < 500) {
                    onEvent.accept(
                            "Your car could not handle the route and broke down. Unfortunately, you do not have " +
                                    "enough money for repairs, so you have been forced to retire from the race.",
                            null);
                    stopRace();
                } else {
                    onEvent.accept(
                            "Your car could not handle the route and broke down. However, you can pay $500 and " +
                                    "lose 10 minutes for repairs",
                            (accept) -> {
                                if (accept) {
                                    player.setMoney(player.getMoney() - 500);
                                    pitDuration = 10;
                                } else {
                                    stopRace();
                                }
                            });
                }
                break;
            }
        }
        return breakdownOccurred;
    }

    /**
     * Creates a weather event if the selected route supports it, otherwise does nothing
     */
    private void weatherEvent(Route selected) {
        if (selected.getWeatherEvent() != null) {
            String eventString = String.format(
                    "The %s route has been closed due to %s. You and %d cars have been forced to retire from the race",
                    selected.getName(), selected.getWeatherEvent(),
                    sortedCars.stream()
                            .filter(car -> car.getSelectedRoute() == selected)
                            .count() - 1);
            onEvent.accept(eventString, null);
            stopRace();
        }
    }

    /**
     * Creates a traveller event
     */
    private void travellerEvent() {
        onEvent.accept("You see someone waving at you on the side of the road. Do you stop and pick them up?",
                (accept) -> {
                    if (accept) {
                        player.setMoney(player.getMoney() + 750);
                        player.addTotalPrizeMoney(750);
                        pitDuration = 5;
                    }
                });
    }

    /**
     * Refuels the car if the player decided to pit
     */
    private void checkShouldPit() {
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

    /**
     * Checks whether the player completed the race or ran out of fuel
     * @param selected The selected route
     */
    private void checkRaceCompletion(Route selected) {
        if (playerCar.getTotalDistanceTravelled() >= selected.getDistance() * 1000) {
            carStandings.addAll(sortedCars);
            printStandings();
            DecimalFormat df = new DecimalFormat("$##,###");
            int prizeMoney = calculatePrizeMoney(selectedRace.getPrizeMoney(), position);
            System.out.printf("You earned %s for finishing at position %d\n", df.format(prizeMoney), position);
            player.addMoney(prizeMoney);
            player.addTotalPrizeMoney(prizeMoney);
            stopRace();
        } else if (playerCar.getRangeRemaining() <= 0) {
            onEvent.accept("You ran out of fuel and had to retire from the race", null);
            stopRace();
        }

    }

    /**
     * Function that gets called every tick and is responsible for simulating the race
     */
    private void mainLoop() {
        ArrayList<Car> carsToRemove = new ArrayList<>();
        Route selected = selectedRace.getSelectedRoute();
        double closestFuelStop = getClosestFuelStop(playerCar.getSelectedRoute(),
                playerCar.getTotalDistanceTravelled()) * 1000;
        moveCars(carsToRemove);
        minutesElapsed++;
        sortedCars.sort(Comparator.comparingDouble(Car::getRacePercentage).reversed());
        if (minutesElapsed > selectedRace.getDuration() * 60) {
            onEvent.accept("The time limit for this race has been exceeded", null);
            stopRace();
        }
        if (minutesElapsed == 60 + randomDelay) {
            boolean breakdownOccurred = checkBreakDownEvent();
            if (!breakdownOccurred && randDouble(0, 1) < WEATHER_EVENT_CHANCE) {
                weatherEvent(selected);
            } else if (randDouble(0, 1) < STRANDED_TRAVELLER_CHANCE) {
                travellerEvent();
            }
        }
        if (playerCar.getTotalDistanceTravelled() > closestFuelStop) {  // check if player crossed over a fuel stop
            checkShouldPit();
        }
        checkRaceCompletion(selected);
    }

    /**
     * Prints the final race standings to the console, this and related functions will be removed later
     *
     * @deprecated
     */
    @Deprecated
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
            System.out.printf("%s%s: %s\n", position, suffix, c.name + (c == playerCar ? " (You)" : ""));
            if (c == playerCar) {
                this.position = i + 1;
            }
        }
    }

    /**
     * Calculates how much prize money the player should win based on their finishing position
     *
     * @param prizePool How much prize money this race awards
     * @param position  The position the player finished in
     * @return How much prize money the player should receive
     */
    private int calculatePrizeMoney(double prizePool, int position) {
        if (position <= 0) {
            throw new IllegalArgumentException("Position must be at least 1");
        }
        return (int)(prizePool * (1 / (double) position));
    }

    /**
     * Gets the closest fuel stop that the player has not already passed
     *
     * @param selected          The selected route
     * @param distanceTravelled How far the player has travelled
     * @return The position of the closest fuel stop
     */
    private double getClosestFuelStop(Route selected, double distanceTravelled) {
        double distanceTravelledKm = distanceTravelled / 1000;
        double closestStop = Double.MAX_VALUE;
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

    /**
     * Checks if the player should suffer a breakdown. Chance is inversely proportional to the car's reliability
     *
     * @return Whether the car should break down
     */
    private boolean breakdownCheck() {
        double reliabilityThreshold = playerCar.getReliability() / 100;
        double breakdown = randDouble(0, 1);
        return breakdown < reliabilityThreshold;
    }

    /**
     * Stops the race immediately
     */
    public void stopRace() {
        player.completeRace();
        timer.stop();
        onFinished.run();
    }

    /**
     * @see RaceController#toggleShouldPit()
     */
    public void toggleShouldPit() {
        shouldPit = !shouldPit;
    }

    /**
     * Returns random integer between <code>low</code> and <code>high</code> inclusive
     *
     * @param low  Lower bound
     * @param high Upper bound
     * @return Random integer
     */
    private int randInt(int low, int high) {
        return rand.nextInt((high - low) + 1) + low;
    }

    /**
     * Returns random double between <code>low</code> and <code>high</code> inclusive
     *
     * @param low  Lower bound
     * @param high Upper bound
     * @return Random integer
     */
    private double randDouble(double low, double high) {
        return rand.nextDouble(high - low) + low;
    }
}
