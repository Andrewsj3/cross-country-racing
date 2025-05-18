package seng201.team032.models;

import java.io.*;
import java.util.ArrayList;

/**
 * Represents a playable race.
 *
 * @author jkr81
 */
public class Race implements Serializable {
    @Serial
    private static final long serialVersionUID = 1329359866721376664L;
    /**
     * The name of this race
     */
    private final String name;
    /**
     * The duration of this race in hours, also serves as the time limit for the race
     */
    // ignore the fact that each race has a duration of 2 hours, that's a coincidence
    private final double duration;
    /**
     * How many opponents this race features
     */
    private final int entries;
    /**
     * The prize money awarded for coming in 1st place, prize money for lower positions decreases drastically
     */
    private final int prizeMoney;
    /**
     * The routes available for this race
     */
    private final ArrayList<Route> routes = new ArrayList<>();
    /**
     * The route the player will take for this race
     */
    private Route selectedRoute;

    /**
     * Constructs a new race, with no routes. Routes that can be taken to
     * complete the race should be added to it after it is made.
     *
     * @param duration   the duration in hours
     * @param entries    the number of cars in the race
     * @param prizeMoney the prize money up for grabs
     */
    public Race(String name, double duration, int entries, int prizeMoney) {
        this.name = name;
        this.duration = duration;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
    }

    /**
     * Reads a race from disk
     *
     * @param filename the file where the races are stored
     * @return A race
     */
    public static Race readFromDisk(String filename) {
        try (FileInputStream fstream = new FileInputStream(
                filename); ObjectInputStream objReader = new ObjectInputStream(fstream)) {
            return (Race) objReader.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Gets the selected route
     *
     * @return The selected route
     */
    public Route getSelectedRoute() {
        return selectedRoute;
    }

    /**
     * Sets the selected route, checking that it's in the list of routes available for this race
     *
     * @param newRoute the route to select
     * @return Whether the operation was successful
     */
    public boolean setSelectedRoute(Route newRoute) {
        if (routes.contains(newRoute)) {
            selectedRoute = newRoute;
            return true;
        }
        return false;
    }

    /**
     * Gets the routes that can be taken to complete the race.
     *
     * @return the race's routes
     */
    public ArrayList<Route> getRoutes() {
        return routes;
    }

    /**
     * Adds a route that can be taken to complete the race.
     *
     * @param route the new route
     */
    public void addRoute(Route route) {
        routes.add(route);
    }

    /**
     * Gets the duration in hours.
     *
     * @return the duration in hours
     */
    public double getDuration() {
        return duration;
    }

    /**
     * Gets the number of cars in the race.
     *
     * @return the number of cars in the race
     */
    public int getEntries() {
        return entries;
    }

    /**
     * Gets the prize money.
     *
     * @return the prize money
     */
    public int getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * Gets the race's name.
     *
     * @return the name of the race
     */
    public String getName() {
        return name;
    }

    /**
     * Given a filename, writes the current object to disk
     *
     * @param filename the file to write to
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
