package seng201.team032.models;

import java.util.ArrayList;

/**
 * Describes a car, with <code>carStats</code> initially being the base stats and <code>maxCarStats</code> being the
 * maximum values for each stat
 *
 * @author jan169
 */
public class Car {
    private String name;
    private int cost;
    private ArrayList<TuningPart> tuningParts;
    private CarStats carStats;
    private CarStats maxCarStats;
}
