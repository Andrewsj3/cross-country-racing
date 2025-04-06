package seng201.team032.models;

import java.util.ArrayList;


/**
 * Player class which holds the player's name, the chosen season length, and
 * the currently owned cars
 *
 * @author jan169
 */
public class Player {
    private final String name;
    private final int seasonLength;
    private final int totalPrizeMoney;
    private final int money;
    private final ArrayList<Car> cars;

    public Player(String name, int seasonLength) {
        this.name = name;
        this.totalPrizeMoney = 0;
        this.seasonLength = seasonLength;
        this.money = 0;
        this.cars = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getTotalPrizeMoney() {
        return totalPrizeMoney;
    }

    public int getSeasonLength() {
        return seasonLength;
    }

    public int getMoney() {
        return money;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }
}
