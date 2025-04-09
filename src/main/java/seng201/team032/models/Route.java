package seng201.team032.models;

/**
 * Represents a route for a given race.
 * @author jkr81
 */
public class Route {
    private final String description;
    private final double distance;
    //private ArrayList<FuelStop> fuelStops;
    private final int difficulty;

    /**
     * Constructor
     * @param description   the description; should explain terrain, etc.
     * @param distance      the distance in kilometres.
     * @param difficulty    estimated difficulty on a scale from 1 to 5.
     */
    public Route(String description, double distance, int difficulty) {
        this.description = description;
        this.distance = distance;
        this.difficulty = difficulty;
    }

    /**
     * Gets the description.
     * @return the description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the distance in kilometres.
     * @return the distance in kilometres.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Gets the difficulty.
     * @return estimated difficulty on a scale from 1 to 5.
     */
    public int getDifficulty() {
        return difficulty;
    }
}
