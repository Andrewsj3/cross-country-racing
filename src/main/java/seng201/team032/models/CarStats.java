package seng201.team032.models;

/**
 * Describes the various statistics of a car, including its top speed, and the furthest distance it can travel
 * before having to refuel. This is also used by the {@link TuningPart} class.
 *
 * @author jan169
 */
public class CarStats {
    public static final String MODIFY_IMMUTABLE_MSG = "Cannot alter state of immutable CarStats instance";
    public static final double HANDLING_MAX = 10;
    public static final double RELIABILITY_MAX = 100;
    public final boolean isModifiable;
    private double speed;
    private double handling;
    private double reliability;
    private double maxRange;  // changed name from fuel economy as this better reflects what was meant by the stat

    /**
     * Constructs an immutable instance of the class. Used for a car's maximum stats, and for tuning parts.
     *
     * @param speed       The car's top speed in km
     * @param handling    How well the car handles corners (0-10)
     * @param reliability The chance the car won't break down during a race (0-100%)
     * @param maxRange    The maximum distance the car can travel before having to refuel
     */
    public CarStats(double speed, double handling, double reliability, double maxRange) {
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.maxRange = maxRange;
        this.isModifiable = false; // prevents this object's state from being mutated
    }

    /**
     * Constructs an instance of the class that is allowed to be mutable. Should be used only for a car's initial stats.
     *
     * @param speed        The car's top speed in km
     * @param handling     How well the car handles corners (0-10)
     * @param reliability  The chance the car won't break down during a race (0-100%)
     * @param maxRange     The maximum distance the car can travel before having to refuel
     * @param isModifiable Whether the stats can be changed once set
     */
    public CarStats(double speed, double handling, double reliability, double maxRange, boolean isModifiable) {
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.maxRange = maxRange;
        this.isModifiable = isModifiable;
    }

    /**
     * Gets the top speed of the car.
     *
     * @return The car's speed in km/h
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Adds {@code deltaSpeed} to the car's top speed, capping it at {@code limit}.
     *
     * @param deltaSpeed The speed amount to be added
     * @param limit      The maximum possible top speed for this car
     */
    public void addSpeed(double deltaSpeed, double limit) {
        if (isModifiable) {
            this.speed += deltaSpeed;
            this.speed = Math.min(this.speed, limit);
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Subtracts {@code deltaSpeed} from the car's top speed. It is assumed that these methods will never decrease
     * the stat below 0.
     *
     * @param deltaSpeed The speed amount to be subtracted
     */
    public void subSpeed(double deltaSpeed) {
        if (isModifiable) {
            this.speed -= deltaSpeed;
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Gets the car's handling, on a scale of 0-10.
     *
     * @return The car's handling value
     */
    public double getHandling() {
        return handling;
    }

    /**
     * Adds {@code deltaHandling} to the car's handling, capping it at {@code limit}.
     *
     * @param deltaHandling The handling value to be added
     * @param limit         The car's maximum possible handling (<= 10)
     */
    public void addHandling(double deltaHandling, double limit) {
        if (isModifiable) {
            this.handling += deltaHandling;
            this.handling = Math.min(this.handling, limit);
            this.handling = Math.min(this.handling, HANDLING_MAX);
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Subtracts {@code deltaHandling} from the car's handling stat.
     *
     * @param deltaHandling The handling value to be subtracted
     */
    public void subHandling(double deltaHandling) {
        if (isModifiable) {
            this.handling -= deltaHandling;
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Gets the maximum distance the car can travel before refuelling. Note this can decrease depending on the route.
     *
     * @return The maximum distance in km
     */
    public double getMaxRange() {
        return maxRange;
    }

    /**
     * Adds {@code deltaRange} to the car's max range, capping it at {@code limit}
     *
     * @param deltaRange The range to be added
     * @param limit      The car's maximum possible range
     */
    public void addMaxRange(double deltaRange, double limit) {
        if (isModifiable) {
            this.maxRange += deltaRange;
            this.maxRange = Math.min(this.maxRange, limit);
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Subtracts {@code deltaRange} from the car's max range.
     *
     * @param deltaRange The range to be subtracted
     */
    public void subMaxRange(double deltaRange) {
        if (isModifiable) {
            this.maxRange -= deltaRange;
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Gets the car's reliability value from 0-100. This is the chance the car will not suffer a breakdown during the
     * race.
     *
     * @return The car's reliability
     */
    public double getReliability() {
        return reliability;
    }

    /**
     * Adds {@code deltaReliability} to the car's reliability value, capping it at {@code limit}
     *
     * @param deltaReliability The reliability value to be added
     * @param limit            The car's maximum possible reliability value
     */
    public void addReliability(double deltaReliability, double limit) {
        if (isModifiable) {
            this.reliability += deltaReliability;
            this.reliability = Math.min(this.reliability, limit);
            this.reliability = Math.min(this.reliability, RELIABILITY_MAX);
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }

    /**
     * Subtracts {@code deltaReliability} from the car's reliability stat
     *
     * @param deltaReliability The reliability value to be subtracted
     */
    public void subReliability(double deltaReliability) {
        if (isModifiable) {
            this.reliability -= deltaReliability;
        } else {
            throw new IllegalStateException(MODIFY_IMMUTABLE_MSG);
        }
    }
}
