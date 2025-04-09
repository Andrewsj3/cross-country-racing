package seng201.team032.models;

import java.util.ArrayList;

/**
 * Represents a playable race.
 * @author jkr81
 */
public class Race {
    private final double duration;
    private ArrayList<Route> routes = new ArrayList<>();
    private final int entries;
    private final int prizeMoney;

    /**
     * Constructor
     * @param duration      the duration in hours.
     * @param entries       the number of cars in the race.
     * @param prizeMoney    the prize money up for grabs.
     */
    public Race(int duration, int entries, int prizeMoney) {
        this.duration = duration;
        this.entries = entries;
        this.prizeMoney = prizeMoney;
    }

    /**
     * Gets the routes that can be taken to complete the race.
     * @return the race's routes.
     */
    public ArrayList<Route> getRoutes() {
        return routes;
    }
}
