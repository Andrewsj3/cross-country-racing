package seng201.team032.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Player class which holds the player's name, the chosen season length, and
 * the currently owned cars and tuning parts
 *
 * @author jan169
 */
public class Player {
    /**
     * How much money the player currently has
     */
    private final IntegerProperty money;
    /**
     * The cars the player currently owns
     */
    private final ArrayList<Car> cars;
    /**
     * The tuning parts the player currently owns
     */
    private final ArrayList<TuningPart> tuningParts;
    /**
     * A combined list of cars and tuning parts, used in places like {@link #getNetWorth()}
     */
    private final ObservableList<Item> items;
    /**
     * Counts how many races the player passed successfully, i.e. without being forced to retire
     */
    private int successfulRaces = 0;
    /**
     * The difficulty of the game
     */
    private Difficulty difficulty;
    /**
     * The total money earned over the course of the game from races as well as rewards from rescuing travellers
     */
    private int totalPrizeMoney;
    /**
     * The car the player is currently using
     */
    private Car activeCar;
    /**
     * The player's display name
     */
    private String name;
    /**
     * How many races the game will last for
     */
    private int seasonLength;
    /**
     * Serves as a counter for the current race. Obviously, it starts at the 1st race
     */
    private int raceNumber = 1;
    /**
     * Stores the player's history of placings, so the average can be calculated
     */
    private ArrayList<Integer> placings;
    /**
     * The race the player has selected
     */
    private Race selectedRace;

    /**
     * Default constructor that ensures the new Player object is valid
     */
    public Player() {
        this.name = "Player";
        this.totalPrizeMoney = 0;
        this.seasonLength = 10;
        this.money = new SimpleIntegerProperty(10000);
        this.cars = new ArrayList<>();
        this.tuningParts = new ArrayList<>();
        this.items = FXCollections.observableArrayList();
        this.difficulty = Difficulty.Normal;
        this.placings = new ArrayList<>();
    }

    /**
     * Gets the player's name
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the player's name after validating it
     *
     * @param name The player's new name
     * @throws NameException
     */
    public void setName(String name) throws NameException {
        validateName(name);
        this.name = name;
    }

    /**
     * Gets the difficulty of the game
     *
     * @return Normal mode or Hard mode
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Gets the number of races the player has successfully completed
     *
     * @return number of successful races
     */
    public int getSuccessfulRaces() {
        return successfulRaces;
    }

    /**
     * Increments successful races; called when the player reaches the end of a race on time
     */
    public void incrementSuccessfulRaces() {
        successfulRaces++;
    }
    /**
     * Sets the difficulty of the game
     *
     * @param newDifficulty the difficulty to change to
     */
    public void setDifficulty(Difficulty newDifficulty) {
        difficulty = newDifficulty;
    }

    /**
     * Get the current race of the season, i.e. 1st race, 2nd race, etc.
     *
     * @return The current race of the season
     */
    public int getRaceNumber() {
        return raceNumber;
    }

    /**
     * Gets the 'net worth' of the player - how much money they have + value of all owned cars and tuning parts
     *
     * @return Player's 'net worth'
     */
    public int getNetWorth() {
        int netWorth = getMoney();
        for (Item item : items) {
            netWorth += item.getSellPrice(difficulty);
        }
        return netWorth;
    }

    /**
     * Increments the race counter and remembers the placing when a race is completed
     *
     * @param placing the player's placing
     */
    public void completeRace(int placing) {
        placings.add(placing);
        ++raceNumber;
    }

    /**
     * Gets the player's total prize money
     *
     * @return totalPrizeMoney
     */
    public int getTotalPrizeMoney() {
        return totalPrizeMoney;
    }

    /**
     * Gets the chosen season length
     *
     * @return seasonLength
     */
    public int getSeasonLength() {
        return seasonLength;
    }

    /**
     * Sets the season length after validating it
     *
     * @param seasonLength The new season length
     * @throws IllegalArgumentException
     */
    public void setSeasonLength(int seasonLength) throws IllegalArgumentException {
        validateSeasonLength(seasonLength);
        this.seasonLength = seasonLength;
    }

    /**
     * Gets the player's current balance
     *
     * @return money
     */
    public int getMoney() {
        return money.get();
    }

    /**
     * Sets the player's current balance
     *
     * @param val the new balance
     */
    public void setMoney(int val) {
        money.set(val);
    }

    /**
     * Adds prize money to the total money earned over the course of the game
     *
     * @param money How much money to add
     */
    public void addTotalPrizeMoney(int money) {
        totalPrizeMoney += money;
    }

    /**
     * Gets the property for the player's current balance
     *
     * @return the property
     */
    public IntegerProperty moneyProperty() {
        return money;
    }

    /**
     * Adds money to the player's current balance
     *
     * @param money How much money to add
     */
    public void addMoney(double money) {
        this.money.set(getMoney() + (int) money);
    }

    /**
     * Gets the player's currently owned cars
     *
     * @return cars
     */
    public ArrayList<Car> getCars() {
        return cars;
    }

    /**
     * Gets the player's currently owned tuning parts
     *
     * @return tuning parts
     */
    public ArrayList<TuningPart> getTuningParts() {
        return tuningParts;
    }

    /**
     * Gets the player's currently owned cars and tuning parts
     *
     * @return items
     */
    public ObservableList<Item> getItems() {
        return items;
    }

    /**
     * Gets the active car
     *
     * @return active car
     */
    public Car getActiveCar() {
        return activeCar;
    }

    /**
     * Sets the active car; must be owned by the player
     *
     * @param car the new active car
     */
    public void setActiveCar(Car car) {
        if (car == null || cars.contains(car)) {
            activeCar = car;
        } else {
            throw new IllegalArgumentException("Must own a car for it to be active");
        }
    }

    /**
     * Returns <code>true</code> if the player owns a car of the same model
     * as the given car.
     *
     * @param car car to be checked
     * @return <code>true</code> if owned
     */
    public boolean ownsCar(Car car) {
        for (Car ownedCar : cars) {
            if (ownedCar.name.equals(car.name)) return true;
        }
        return false;
    }

    /**
     * Gets an array of the player's placings
     * @return placings
     */
    public ArrayList<Integer> getPlacings() {
        return placings;
    }

    /**
     * Validates the new name according to the restrictions in the project requirements
     *
     * @param name The name to be validated
     * @throws NameException
     */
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

    /**
     * Validates that the season length is within limits
     *
     * @param seasonLength How many races the player will participate in
     * @throws IllegalArgumentException
     */
    private void validateSeasonLength(int seasonLength) throws IllegalArgumentException {
        if (seasonLength < 5 || seasonLength > 15) {
            throw new IllegalArgumentException("Season length must be between 5 and 15");
        }
    }

    /**
     * Gets the selected race
     *
     * @return the selected race
     */
    public Race getSelectedRace() {
        return selectedRace;
    }

    /**
     * Sets the selected race
     *
     * @param r the chosen race
     */
    public void setSelectedRace(Race r) {
        selectedRace = r;
    }
}
