package seng201.team032.models;

/**
 * Represents a route for a given race.
 * @author jkr81
 */
public class Route {
    private String description;
    private double distance;
    //private ArrayList<FuelStop> fuelStops;
    private int difficulty;

    /**
     * Constructor
     * @param description   the description; should explain terrain, etc.
     * @param distance      the distance in kilometres.
     * @param difficulty    estimated difficulty on a scale from 1 to 5.
     */
    public Route(String description, double distance, int difficulty) {
        this.description = description;
        this.distance = distance;
    }
}
