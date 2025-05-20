package seng201.team032.models;

import seng201.team032.services.DiskService;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * Used to alter a car's stats, although it cannot exceed the car's maximum stats and the same type of tuning part
 * cannot be applied twice.
 *
 * @author jan169
 */
public final class TuningPart extends DiskService implements Item, Serializable {
    /**
     * Message for when a tuning part is created without {@link #improvements} being immutable
     */
    public static final String TUNING_PART_IMMUTABLE_MSG = "Tuning parts must be immutable";
    @Serial
    private static final long serialVersionUID = 8245284677502414239L;
    /**
     * The name of the tuning part
     */
    private final String name;
    /**
     * The cost of the tuning part
     */
    private final int cost;
    /**
     * A sentence describing what the tuning part does
     */
    private final String description;
    /**
     * The improvements this tuning part adds to a car
     */
    private final CarStats improvements;


    /**
     * Creates a new tuning part
     *
     * @param name         The name of the tuning part, e.g. 'Racing Exhaust'
     * @param cost         The cost in dollars of the tuning part
     * @param description  1-2 sentences describing what the tuning part does
     * @param improvements The improvements the tuning part adds to the car
     */
    public TuningPart(String name, int cost, String description, CarStats improvements) {
        this.name = name;
        this.cost = cost;
        this.description = description;
        this.improvements = improvements;
        if (this.improvements.isModifiable) {
            // A tuning part's stats cannot be changed
            throw new IllegalStateException(TUNING_PART_IMMUTABLE_MSG);
        }
    }

    /**
     * Gets the cost of the tuning part
     *
     * @return The tuning part's cost
     */
    public int getCost() {
        return cost;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return this.name;
    }

    public String name() {
        return name;
    }

    public String description() {
        return description;
    }

    public CarStats improvements() {
        return improvements;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (TuningPart) obj;
        return Objects.equals(this.name, that.name) && this.cost == that.cost && Objects.equals(this.description,
                that.description) && Objects.equals(this.improvements, that.improvements);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, cost, description, improvements);
    }
}
