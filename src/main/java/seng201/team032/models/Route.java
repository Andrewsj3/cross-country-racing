package seng201.team032.models;

import seng201.team032.services.RaceService;

import java.io.*;
import java.util.ArrayList;

/**
 * Represents a route for a given race.
 *
 * @author jkr81
 */
public class Route implements Serializable {
    @Serial
    private static final long serialVersionUID = 4787652197191630079L;
    /**
     * A short one-sentence description of what this route is like
     */
    private final String description;
    /**
     * The name of this route
     */
    private final String name;
    /**
     * If a weather event happens, this string details the cause. e.g. Mountains route closed due to blizzard
     */
    private final String weatherEvent;
    /**
     * The length of this route in km
     */
    private final double distance;
    /**
     * The difficulty of this route on a scale of 1-3. This is also used for the breakdown event in that it controls
     * how many times {@link RaceService#breakdownCheck()} should run
     */
    private final int difficulty;
    /**
     * An array of fuel stop positions
     */
    private final ArrayList<Double> fuelStops = new ArrayList<>();
    /**
     * A measure of how 'curvy' the route is from 0-1. Higher values of curviness slow down cars more.
     */
    private final double curviness;

    /**
     * Constructs a new route, with no fuel stops. Fuel stops should be added
     * to the route after it is made.
     *
     * @param description the description; should explain terrain, etc.
     * @param distance    the distance in kilometres
     * @param difficulty  estimated difficulty on a scale from 1 to 5
     */
    public Route(String name, String description, String weatherEvent, double distance, int difficulty,
                 double curviness) {
        this.name = name;
        this.description = description;
        this.weatherEvent = weatherEvent;
        this.distance = distance;
        this.difficulty = difficulty;
        this.curviness = curviness;
    }

    /**
     * Reads a route from disk
     *
     * @param filename the file to read from
     * @return A new route
     */
    public static Route readFromDisk(String filename) {
        try (FileInputStream fstream = new FileInputStream(
                filename); ObjectInputStream objReader = new ObjectInputStream(fstream)) {
            return (Route) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Gets the fuel stop positions from the start of the route.
     *
     * @return an array of the fuel stop positions in kilometres
     */
    public ArrayList<Double> getFuelStops() {
        return fuelStops;
    }

    /**
     * Adds a fuel stop.
     *
     * @param position the position of the new fuel stop in kilometres from
     *                 the beginning of the route
     */
    private void addFuelStop(double position) {
        fuelStops.add(position);
    }

    /**
     * Gets the string used for weather events if applicable, returns null otherwise
     *
     * @return The weather event associated with this route
     */
    public String getWeatherEvent() {
        return weatherEvent;
    }

    /**
     * Gets the curviness of the route, which affects the car's speed based on its handling
     *
     * @return The curviness of the route
     */
    public double getCurviness() {
        return curviness;
    }

    /**
     * Gets the distance between fuel stops, which are equally spaced
     *
     * @return Distance between fuel stops
     */
    public double getFuelStopDistance() {
        return fuelStops.getFirst();
    }

    /**
     * Populates the route with periodic fuel stops
     *
     * @param kmSeparation Separation between fuel stops in kilometres
     */
    public void setFuelStopDistance(double kmSeparation) {
        fuelStops.clear();  // making sure we only have one set of fuel stops
        for (double i = kmSeparation; /*Avoid adding a fuel stop right away*/ i < this.distance; i += kmSeparation) {
            addFuelStop(i);
        }
    }

    /**
     * Gets the description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the distance in kilometres.
     *
     * @return the distance in kilometres
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Gets the difficulty.
     *
     * @return estimated difficulty on a scale from 1 to 5
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Gets the route's name
     *
     * @return the name of the route
     */
    public String getName() {
        return name;
    }

    /**
     * Writes the current object to disk
     *
     * @param filename The file to write to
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

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        return name;
    }
}
