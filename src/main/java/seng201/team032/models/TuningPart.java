package seng201.team032.models;


/**
 * Used to alter a car's stats, although it cannot exceed the car's maximum stats and the same type of tuning part
 * cannot be applied twice.
 *
 * @author jan169
 */
public record TuningPart(String name, int cost, String description, CarStats improvements) implements Item {
    public static final String TUNING_PART_IMMUTABLE_MSG = "Tuning parts must be immutable";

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

    public int getCost() {
        return cost;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
