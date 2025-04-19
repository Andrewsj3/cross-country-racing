package seng201.team032.models;


/**
 * Used to alter a car's stats, although it cannot exceed the car's maximum stats and the same type of tuning part
 * cannot be applied twice.
 * @author jan169
 */
public class TuningPart {
    private String name;
    private String description;
    private CarStats improvements;
}
