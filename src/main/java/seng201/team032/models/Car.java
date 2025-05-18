package seng201.team032.models;

import java.io.*;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.BiFunction;

/**
 * Describes a car, with <code>carStats</code> being the initial stats and <code>maxCarStats</code> being the
 * maximum values for each stat
 *
 * @author jan169
 */
public class Car implements Item, Serializable, Cloneable {
    /**
     * Message for when a car tries to apply two of the same tuning part
     */
    public static final String DUPLICATE_TUNING_PART_MSG = "You can't apply the same part twice";
    /**
     * Message for when the car tries to remove a tuning part that is not equipped
     */
    public static final String MISSING_TUNING_PART_MSG = "Tuning part not found";
    /**
     * Message for when a car is created without {@link #baseStats} and {@link  #maxCarStats} being immutable
     */
    public static final String IMMUTABLE_CAR_STATS_MSG = "Both base stats and max stats must be immutable";
    // Yet none of these messages get used outside of tests
    @Serial
    private static final long serialVersionUID = -1351284581979684038L;
    /**
     * The name of the car
     */
    public final String name;
    /**
     * The cost of the car in dollars
     */
    public final int cost;
    // These above attributes are public because they have no internal state and are declared final, so there is no need
    // for getters or setters
    /**
     * The base stats of the car, i.e. this is how the car performs with no tuning parts
     */
    private final CarStats baseStats;
    /**
     * Stats added by tuning parts. This is the only CarStat that is allowed to be mutable;
     */
    private final CarStats addedStats;
    /**
     * The maximum stats of the car which define a limit for each stat. Trying to upgrade beyond this has no effect
     */
    private final CarStats maxCarStats;
    /**
     * A set of tuning parts installed on the car
     */
    private final HashSet<TuningPart> tuningParts;
    /**
     * The route selected by this car. This is here because opponent cars choose routes at random, so when we create
     * them, they have to be able to choose which route they take
     */
    private transient Route selectedRoute;
    /**
     * The distance in metres the car has travelled so far this race
     */
    private transient double distanceTravelledMetres = 0;
    /**
     * The distance in metres the car can travel until it runs out of fuel. Equivalent to {@link #getMaxRange()}
     * - {@link #distanceTravelledMetres}
     */
    private transient double rangeRemaining = 0;

    /**
     * @param name        The name of the car
     * @param cost        The cost in dollars
     * @param baseStats   The car's initial stats which cannot be changed
     * @param maxCarStats The car's maximum stats which cannot be changed
     */
    public Car(String name, int cost, CarStats baseStats, CarStats maxCarStats) {
        this.name = name;
        this.cost = cost;
        this.tuningParts = new HashSet<>();
        this.baseStats = baseStats;
        this.addedStats = new CarStats(0, 0, 0, 0, true);
        this.maxCarStats = maxCarStats;
        if (baseStats.isModifiable || maxCarStats.isModifiable) {
            throw new IllegalStateException(IMMUTABLE_CAR_STATS_MSG);
        }
    }

    /**
     * Reads a car from disk
     *
     * @param filename The file to read from
     * @return A new car
     */
    public static Car readFromDisk(String filename) {
        try (FileInputStream fstream = new FileInputStream(
                filename); ObjectInputStream objReader = new ObjectInputStream(fstream)) {
            return (Car) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Gets the selected route
     *
     * @return The selected route
     */
    public Route getSelectedRoute() {
        return selectedRoute;
    }

    /**
     * Sets the selected route
     *
     * @param selected The route to select
     */
    public void setSelectedRoute(Route selected) {
        selectedRoute = selected;
    }

    /**
     * Gets the total distance travelled for the current race
     *
     * @return race distance travelled
     */
    public double getTotalDistanceTravelled() {
        return distanceTravelledMetres;
    }

    /**
     * Gets the percentage of the race the car has completed
     *
     * @return Race completion percentage
     */
    public double getRacePercentage() {
        return distanceTravelledMetres / (selectedRoute.getDistance() * 1000) * 100;
    }

    /**
     * Gets the distance in metres the car can travel in one minute
     *
     * @return average distance per minute
     */
    public double getDistancePerMinute() {
        return getSpeed() * 1000 / 60;
    }

    /**
     * @param metres Metres to travel
     */
    public void travel(double metres) {
        distanceTravelledMetres += metres;
    }

    /**
     * Resets the distance travelled. Should be called from RaceController before starting a race
     */
    public void resetDistanceTravelled() {
        distanceTravelledMetres = 0;
    }

    /**
     * Moves the car, taking into account the curviness of the route and the car's handling.
     *
     * @param raceRoute   The selected route
     * @param pitDuration How many in-game minutes the car should pit for
     */
    public void move(Route raceRoute, int pitDuration) {
        // to recap, handling works (somewhat) like this:
        // 0 - physically incapable of turning
        // 10 - can turn on a dime, i.e. can take any corner at full speed
        // Curviness works like this:
        // 0.0 - route is effectively a straight line
        // 1.0 - route is a tight circle
        if (pitDuration > 0) {
            return;
        }
        double avgDistance = getDistancePerMinute();
        double routeCurviness = raceRoute.getCurviness();
        double handling = getHandling();
        double slowdownFactor = Math.sqrt(routeCurviness) * (1 - handling / 10);
        double distanceToTravel = avgDistance - (avgDistance * slowdownFactor);
        // This formula results in no slowdown when handling is at max. When handling is 0, the slowdown factor is
        // proportional to the square root of the route's curviness. This is to make earlier routes more difficult
        // when a car has low handling
        travel(distanceToTravel);
        rangeRemaining -= distanceToTravel;
    }

    /**
     * Similar to {@link #move} but alters the distance travelled by a random percentage between -3% and 6%. This is
     * used to spread out the other cars to make the race feel more realistic
     *
     * @param raceRoute The selected route
     * @param randFunc  The function that returns the random percentage
     */
    public void move(Route raceRoute, BiFunction<Double, Double, Double> randFunc) {
        // to recap, handling works (somewhat) like this:
        // 0 - physically incapable of turning
        // 10 - can turn on a dime, i.e. can take any corner at full speed
        // Curviness works like this:
        // 0.0 - route is effectively a straight line
        // 1.0 - route is a tight circle
        double avgDistance = getDistancePerMinute();
        double routeCurviness = raceRoute.getCurviness();
        double handling = getHandling();
        double slowdownFactor = Math.sqrt(routeCurviness) * (1 - handling / 10);
        double distanceToTravel = avgDistance - (avgDistance * slowdownFactor);
        // This formula results in no slowdown when handling is at max. When handling is 0, the slowdown factor is
        // proportional to the square root of the route's curviness. This is to make earlier routes more difficult
        // when a car has low handling
        double randomPercentage = randFunc.apply(-10d, 10d) / 100;
        travel(distanceToTravel + (randomPercentage * distanceToTravel));
    }

    /**
     * Gets the tuning parts currently applied to this car
     *
     * @return The set of tuning parts currently applied
     */
    public HashSet<TuningPart> getTuningParts() {
        return tuningParts;
    }

    /**
     * Gets the base stats of the car
     *
     * @return The car's base stats
     */
    public CarStats getBaseStats() {
        return baseStats;
    }

    /**
     * Gets the stat limits of the car
     *
     * @return The car's maximum stats
     */
    public CarStats getMaxCarStats() {
        return maxCarStats;
    }

    /**
     * Gets the car's top speed, capped at {@code maxSpeed}
     *
     * @return The car's top speed in km/h
     */
    public double getSpeed() {
        double baseSpeed = baseStats.getSpeed();
        double addedSpeed = addedStats.getSpeed();
        double maxSpeed = maxCarStats.getSpeed();
        return Math.min(baseSpeed + addedSpeed, maxSpeed);
    }

    /**
     * Gets the car's handling value from 0-10
     *
     * @return The car's handling
     */
    public double getHandling() {
        double baseHandling = baseStats.getHandling();
        double addedHandling = addedStats.getHandling();
        double maxHandling = maxCarStats.getHandling();
        return Math.min(baseHandling + addedHandling, Math.min(maxHandling, CarStats.HANDLING_MAX));
    }

    /**
     * Gets the car's reliability percentage
     *
     * @return The car's reliability
     */
    public double getReliability() {
        double baseReliability = baseStats.getReliability();
        double addedReliability = addedStats.getReliability();
        double maxReliability = maxCarStats.getReliability();
        return Math.min(baseReliability + addedReliability, Math.min(maxReliability, CarStats.RELIABILITY_MAX));
    }

    /**
     * Gets the car's maximum range in km
     *
     * @return The car's range
     */
    public double getMaxRange() {
        double baseRange = baseStats.getMaxRange();
        double addedRange = addedStats.getMaxRange();
        double maxRange = maxCarStats.getMaxRange();
        return Math.min(baseRange + addedRange, maxRange);
    }

    /**
     * Adds the tuning part to the list of tuning parts and applies the improvements from the tuning part, checking
     * first that the same type of tuning part hasn't already been applied
     *
     * @param tp The tuning part to be added
     */
    public void addTuningPart(TuningPart tp) {
        if (tuningParts.contains(tp)) {
            throw new IllegalArgumentException(DUPLICATE_TUNING_PART_MSG);
        } else {
            tuningParts.add(tp);
            applyTuningPart(tp);
        }
    }

    /**
     * Removes the tuning part from the car and undoes the improvements, checking that it is currently applied first
     *
     * @param tp The tuning part to be removed
     */
    public void removeTuningPart(TuningPart tp) {
        if (!tuningParts.remove(tp)) {
            throw new NoSuchElementException(MISSING_TUNING_PART_MSG);
        }
        undoTuningPart(tp);

    }

    /**
     * Gets the cost of the car
     *
     * @return The car's cost
     */
    public int getCost() {
        return cost;
    }

    /**
     * Gets the sell price of the car. If the car has tuning parts equipped, then the sell price of those parts are
     * included as well
     *
     * @return The sell price
     */
    public int getSellPrice() {
        int price = Item.super.getSellPrice();
        for (TuningPart tp : tuningParts)
            price += tp.getSellPrice();
        return price;
    }

    /**
     * Applies each improvement from the tuning part to the current car's stats.
     *
     * @param tp The tuning part to be applied
     */
    private void applyTuningPart(TuningPart tp) {
        addedStats.addSpeed(tp.improvements().getSpeed());
        addedStats.addHandling(tp.improvements().getHandling());
        addedStats.addReliability(tp.improvements().getReliability());
        addedStats.addMaxRange(tp.improvements().getMaxRange());
    }

    /**
     * Very similar to applyTuningPart but removes the improvements from the car's stats.
     *
     * @param tp The tuning part to be removed
     */
    private void undoTuningPart(TuningPart tp) {
        addedStats.subSpeed(tp.improvements().getSpeed());
        addedStats.subHandling(tp.improvements().getHandling());
        addedStats.subReliability(tp.improvements().getReliability());
        addedStats.subMaxRange(tp.improvements().getMaxRange());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return this.name;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return cost == car.cost && Objects.equals(name,
                car.name) && getSpeed() == car.getSpeed() && getMaxRange() == car.getMaxRange() && getHandling() == car.getHandling();
    }

    /**
     * Writes the current object to disk
     *
     * @param filename The file to write to
     */
    public void writeToDisk(String filename) {
        try (FileOutputStream fstream = new FileOutputStream(
                filename); ObjectOutputStream ostream = new ObjectOutputStream(fstream)) {
            ostream.writeObject(this);
            ostream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    /**
     * Gets the distance the car can travel before having to refuel
     *
     * @return The car's current range
     */
    public double getRangeRemaining() {
        return rangeRemaining;
    }

    /**
     * Sets the car's range, used after refuelling the car
     *
     * @param rangeRemaining The car's new range
     */
    public void setRangeRemaining(double rangeRemaining) {
        this.rangeRemaining = rangeRemaining;
    }
}
