package seng201.team032.models;

import java.io.*;

/**
 * Used to alter a car's stats, although it cannot exceed the car's maximum stats and the same type of tuning part
 * cannot be applied twice.
 *
 * @author jan169
 */
public record TuningPart(String name, int cost, String description,
                         CarStats improvements) implements Item, Serializable {
    public static final String TUNING_PART_IMMUTABLE_MSG = "Tuning parts must be immutable";
    @Serial
    private static final long serialVersionUID = 8245284677502414239L;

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
     * Reads a tuning part from disk
     * @param filename The file to read from
     * @return A new tuning part
     */
    public static TuningPart readFromDisk(String filename) {
        try (FileInputStream fstream = new FileInputStream(
                filename); ObjectInputStream objReader = new ObjectInputStream(fstream)) {
            return (TuningPart) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Gets the cost of the tuning part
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

    /**
     * Writes the current object to disk
     * @param filename The file to save the object to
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
}
