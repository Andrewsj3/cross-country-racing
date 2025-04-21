package seng201.team032.models;

import java.util.HashSet;
import java.util.NoSuchElementException;

/**
 * Describes a car, with <code>carStats</code> being the initial stats and <code>maxCarStats</code> being the
 * maximum values for each stat
 *
 * @author jan169
 */
public class Car {
    public static final String DUPLICATE_TUNING_PART_MSG = "You can't apply the same part twice";
    public static final String MISSING_TUNING_PART_MSG = "Tuning part not found";
    public final String name;
    public final int cost;
    // These above attributes are public because they have no internal state and are declared final, so there is no need
    // for getters or setters
    private final CarStats carStats;
    private final CarStats maxCarStats;
    private final HashSet<TuningPart> tuningParts;

    /**
     * @param name        The name of the car
     * @param cost        The cost in dollars
     * @param carStats    The car's initial stats which can be changed with tuning parts
     * @param maxCarStats The car's maximum stats which cannot be changed
     */
    public Car(String name, int cost, CarStats carStats, CarStats maxCarStats) {
        this.name = name;
        this.cost = cost;
        this.tuningParts = new HashSet<>();
        this.carStats = carStats;
        this.maxCarStats = maxCarStats;
    }

    public HashSet<TuningPart> getTuningParts() {
        return tuningParts;
    }

    public CarStats getCarStats() {
        return carStats;
    }

    public CarStats getMaxCarStats() {
        return maxCarStats;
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
     * Applies each improvement from the tuning part to the current car's stats. To ensure the maximum stats are not
     * exceeded, each stat is set to the minimum of the maximum value for that stat and the current value plus the
     * improvement.
     *
     * @param tp The tuning part to be applied
     */
    private void applyTuningPart(TuningPart tp) {
        carStats.addSpeed(tp.improvements.getSpeed(), maxCarStats.getSpeed());
        carStats.addHandling(tp.improvements.getHandling(), maxCarStats.getHandling());
        carStats.addReliability(tp.improvements.getReliability(), maxCarStats.getReliability());
        carStats.addMaxRange(tp.improvements.getMaxRange(), maxCarStats.getMaxRange());
    }

    /**
     * Very similar to applyTuningPart but removes the improvements from the car's stats. Note that bounds checking
     * is unnecessary here
     *
     * @param tp The tuning part to be removed
     */
    private void undoTuningPart(TuningPart tp) {
        carStats.subSpeed(tp.improvements.getSpeed());
        carStats.subHandling(tp.improvements.getHandling());
        carStats.subReliability(tp.improvements.getReliability());
        carStats.subMaxRange(tp.improvements.getMaxRange());
    }
}
