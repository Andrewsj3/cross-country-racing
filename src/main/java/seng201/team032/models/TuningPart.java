package seng201.team032.models;


/**
 * Used to alter a car's stats, although it cannot exceed the car's maximum stats and the same type of tuning part
 * cannot be applied twice.
 *
 * @author jan169
 */
public final class TuningPart {
    public static final String TUNING_PART_IMMUTABLE_MSG = "Tuning parts must be immutable";
    public final String name;
    public final String description;
    public final CarStats improvements;

    /**
     * Creates a new tuning part
     *
     * @param name         The name of the tuning part, e.g. 'Racing Exhaust'
     * @param description  1-2 sentences describing what the tuning part does
     * @param improvements The improvements the tuning part adds to the car
     */
    public TuningPart(String name, String description, CarStats improvements) {
        this.name = name;
        this.description = description;
        this.improvements = improvements;
        if (this.improvements.isModifiable) {
            // A tuning part's stats cannot be changed
            throw new IllegalStateException(TUNING_PART_IMMUTABLE_MSG);
        }
    }
}
