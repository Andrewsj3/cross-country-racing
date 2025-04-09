package seng201.team032.models;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


/**
 * Player class which holds the player's name, the chosen season length, and
 * the currently owned cars
 *
 * @author jan169
 */
public class Player {
    private int totalPrizeMoney;
    private int money;
    private ArrayList<Car> cars;
    private String name;
    private int seasonLength;

    public Player() {
        this.name = "Player";
        this.totalPrizeMoney = 0;
        this.seasonLength = 10;
        this.money = 0;
        this.cars = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) throws NameException {
        validateName(name);
        this.name = name;
    }

    public int getTotalPrizeMoney() {
        return totalPrizeMoney;
    }

    public int getSeasonLength() {
        return seasonLength;
    }

    public void setSeasonLength(int seasonLength) throws IllegalArgumentException {
        validateSeasonLength(seasonLength);
        this.seasonLength = seasonLength;
    }

    public int getMoney() {
        return money;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    private void validateName(String name) throws NameException {
        Pattern validName = Pattern.compile("^[a-zA-Z0-9-_ ]+$");
        Matcher matcher = validName.matcher(name);
        if (name.length() < 3 || name.length() > 15) {
            throw new NameException("Name must be between 3 and 15 characters in length");
        }
        if (!matcher.find()) {
            throw new NameException("Name cannot contain special characters");
        }
    }

    private void validateSeasonLength(int seasonLength) throws IllegalArgumentException {
        if (seasonLength < 5 || seasonLength > 15) {
            throw new IllegalArgumentException("Season length must be between 5 and 15");
        }
    }

}
