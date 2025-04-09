package seng201.team032.models;

import java.util.ArrayList;

/**
 * Represents a route for a given race.
 * @author jkr81
 */
public class Route {
    private final String description;
    private final double distance;
    private ArrayList<Double> fuelStops = new ArrayList<>();
    private final int difficulty;

    /**
     * Constructs a new route, with no fuel stops. Fuel stops should be added
     * to the route after it is made.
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
     * Gets the fuel stop positions from the start of the route.
     * @return an array of the fuel stop positions in kilometres.
     */
    public ArrayList<Double> getFuelStops() {
        return fuelStops;
    }

    /**
     * Adds a fuel stop.
     * @param position the position of the new fuel stop in kilometres from
     *                 the beginning of the route.
     */
    public void addFuelStop(double position) {
        fuelStops.add(position);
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
