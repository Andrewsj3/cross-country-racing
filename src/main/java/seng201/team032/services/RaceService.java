package seng201.team032.services;

import seng201.team032.gui.RaceController;
import seng201.team032.models.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/**
 * Service responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceService {
    /**
     * How many nanoseconds are between ticks
     */
    public static final double TICK_NS = 1e9;
    /**
     * The extra range that spending one minute refuelling will give a car
     */
    private static final int REFUEL_FACTOR = 50000;
    /**
     * The chance for a weather event to occur during the race (10%)
     */
    private static final double WEATHER_EVENT_CHANCE = 0.1;
    /**
     * The chance for a stranded traveller event to occur during the race (10%)
     */
    private static final double STRANDED_TRAVELLER_CHANCE = 0.2;
    /**
     * Dirty hack to handle case where you decline repairs
     */
    private final boolean[] exitNow = {false};
    /**
     * A list of all cars in the race sorted by their final position
     */
    private final ArrayList<Car> carStandings = new ArrayList<>();
    /**
     * A list of all cars in the race sorted by their current position
     */
    private final ArrayList<Car> sortedCars = new ArrayList<>();
    /**
     * A random number generator
     */
    private final Random rand = new Random();
    /**
     * The race selected by the player
     */
    private final Race selectedRace;
    /**
     * The player's currently selected car
     */
    private final Car playerCar;
    /**
     * A reference to the player
     */
    private final Player player;
    /**
     * A random number that controls when random events might happen. Guaranteed to be between 60-90 seconds from race
     * start
     */
    private final int randomDelay;
    /**
     * The player's position once the race ends
     */
    private int playerPlacing;
    /**
     * A list of opponent cars that are suitable for this race
     */
    private ArrayList<Car> opponentChoices;
    /**
     * Determines if the car should refuel at the next pit stop
     */
    private boolean shouldPit = false;
    /**
     * Determines how long the player should pit for. Generally speaking, this controls how many minutes a player
     * should stop, and is used in other situations as well
     */
    private int pitDuration = 0;
    /**
     * Counts how many ticks have passed, each tick represents one minute in-game
     */
    private int minutesElapsed = 0;
    /**
     * Function to run when the race has finished
     */
    private Runnable onFinished;
    /**
     * Function to run every tick, used by {@link RaceController} to draw the UI
     */
    private Runnable onUpdate;
    /**
     * Function that runs whenever events happen, including race finish, breakdowns, or other random events
     */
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
        populateOpponents();
        selectOpponents();
        playerCar = player.getActiveCar();
        playerCar.setSelectedRoute(selectedRace.getSelectedRoute());
        sortedCars.add(playerCar);
        playerCar.resetDistanceTravelled();
        playerCar.setRangeRemaining(playerCar.getMaxRange() * 1000);
        this.player = player;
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
        opponentChoices = DiskService.readFromResource("/cars.ser");
        opponentChoices.sort(Comparator.comparingInt(Car::cost));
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

    /**
     * Gets how many minutes have elapsed in the race
     *
     * @return Time elapsed
     */
    public int getMinutesElapsed() {
        return minutesElapsed;
    }

    /**
     * Moves all cars forward simultaneously
     *
     * @param carsToRemove Array for cars that cross the finish line and should no longer be moved
     */
    private void moveCars(ArrayList<Car> carsToRemove) {
        for (Car c : sortedCars) {
            if (c == playerCar) {
                playerCar.move(playerCar.getSelectedRoute(), pitDuration--);
            } else {
                int advantage = 5 * (player.getDifficulty() == Difficulty.Hard ? 1 : 0);
                c.move(c.getSelectedRoute(), randDouble(-10 + advantage, 10 + advantage));
            }
            if (c.getTotalDistanceTravelled() >= c.getSelectedRoute().getDistance() * 1000) {
                carsToRemove.add(c);
                carStandings.add(c);
            }
        }
        for (Car c : carsToRemove) {
            sortedCars.remove(c);
        }
        onUpdate.run(); // Race completion window was popping up before the UI reflected it, so now the UI updates after
        // the cars are moved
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
                    playerPlacing = selectedRace.getEntries() + 1;
                    onEvent.accept(
                            "Your car could not handle the route and broke down. Unfortunately, you do not have " +
                                    "enough money for repairs, so you have been forced to retire from the race.",
                            null);
                } else {
                    onEvent.accept(
                            "Your car could not handle the route and broke down. However, you can pay $500 and " +
                                    "lose 10 minutes for repairs",
                            (accept) -> {
                                exitNow[0] = !accept; // We can't stop the timer from here, so we have to trigger an
                                // event somewhere else
                                if (accept) {
                                    player.setMoney(player.getMoney() - 500);
                                    pitDuration = 10;
                                }
                            });
                }
                break;
            }
        }

        return breakdownOccurred;
    }

    /**
     * Creates a weather event
     */
    private void weatherEvent(Route selected) {
        String eventString = String.format(
                "The %s route has been closed due to %s. You and %d cars have been forced to retire from the race",
                selected.getName(), selected.getWeatherEvent(),
                sortedCars.stream().filter(car -> car.getSelectedRoute() == selected).count() - 1);
        playerPlacing = selectedRace.getEntries() + 1;
        onEvent.accept(eventString, null);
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
            double rangeToRefuel = playerCar.getMaxRange() * 1000 - playerCar.getRangeRemaining();
            pitDuration = (int) (rangeToRefuel / REFUEL_FACTOR) + 1; // ensure player pits for at least 1 minute
            playerCar.setRangeRemaining(playerCar.getMaxRange() * 1000);
        }
    }

    /**
     * Checks whether the player completed the race or ran out of fuel
     *
     * @param selected The selected route
     */
    private void checkRaceCompletion(Route selected) {
        if (playerCar.getTotalDistanceTravelled() >= selected.getDistance() * 1000) {
            carStandings.addAll(sortedCars);
            int position = 0;
            for (int i = 0; i < carStandings.size(); ++i) {
                if (carStandings.get(i) == playerCar) {
                    position = i + 1;
                }
            }
            int prizeMoney = calculatePrizeMoney(selectedRace.getPrizeMoney(), position);
            player.addMoney(prizeMoney);
            player.addTotalPrizeMoney(prizeMoney);
            player.incrementSuccessfulRaces();
            playerPlacing = position;
            DecimalFormat df = new DecimalFormat("$##,###");
            onEvent.accept(String.format("You earned %s for finishing in position %d", df.format(prizeMoney), position),
                    null);
        } else if (playerCar.getRangeRemaining() <= 0) {
            playerPlacing = selectedRace.getEntries() + 1;
            onEvent.accept("You ran out of fuel and had to retire from the race", null);
        }

    }

    /**
     * Function that gets called every tick and is responsible for simulating the race
     */
    public void mainLoop() {
        if (exitNow[0]) {
            // handle case where player declined repairs
            playerPlacing = selectedRace.getEntries() + 1;
            onEvent.accept("You chose to retire from the race", null);
        }
        ArrayList<Car> carsToRemove = new ArrayList<>();
        Route selected = selectedRace.getSelectedRoute();
        double closestFuelStop = getClosestFuelStop(playerCar.getSelectedRoute(),
                playerCar.getTotalDistanceTravelled()) * 1000;
        moveCars(carsToRemove);
        minutesElapsed++;
        sortedCars.sort(Comparator.comparingDouble(Car::getRacePercentage).reversed());
        if (minutesElapsed > selectedRace.getDuration() * 60) {
            playerPlacing = selectedRace.getEntries() + 1;
            onEvent.accept("The time limit for this race has been exceeded", null);
        }
        if (minutesElapsed == 60 + randomDelay) {
            boolean breakdownOccurred = checkBreakDownEvent();
            if (!breakdownOccurred) {
                if (selected.getWeatherEvent() != null && randDouble(0, 1) < WEATHER_EVENT_CHANCE)
                    weatherEvent(selected);
                else if (selected.getEncounterTravellers() && randDouble(0, 1) < STRANDED_TRAVELLER_CHANCE)
                    travellerEvent();
            }
        }
        if (playerCar.getTotalDistanceTravelled() > closestFuelStop) {  // check if player crossed over a fuel stop
            checkShouldPit();
        }
        checkRaceCompletion(selected);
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
        double difficultyMultiplier = 1;
        if (player.getDifficulty() == Difficulty.Hard) {
            difficultyMultiplier = 1.15;
        }
        return (int) Math.round(difficultyMultiplier * prizePool * (1 / (double) position));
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
        player.completeRace(playerPlacing);
        onFinished.run();
    }

    /**
     * Toggles whether the car should pit at the next fuel stop
     *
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
