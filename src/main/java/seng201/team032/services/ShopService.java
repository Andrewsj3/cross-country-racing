package seng201.team032.services;

import javafx.collections.ObservableList;
import seng201.team032.models.Car;
import seng201.team032.models.Item;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;

import static seng201.team032.MakeCars.CARS_PATH;
import static seng201.team032.MakeParts.PARTS_PATH;

/**
 * Service implementing shop behaviour.
 */
public class ShopService {
    /**
     * The player for the current game.
     */
    private final Player player;

    /**
     * Constructs a ShopService for the given Player.
     *
     * @param player the player wanting to buy/sell
     */
    public ShopService(Player player) {
        this.player = player;
    }

    /**
     * Purchases an item and adds it to the player's owned items, if money
     * is sufficient.
     *
     * @param item the item to purchase
     * @return true if the item was successfully purchased
     */
    public boolean purchaseItem(Item item) {
        if (item.getCost() > player.getMoney()) {
            return false;
        }
        if (item instanceof Car) {
            player.getCars().add((Car) item);
            player.setActiveCar((Car) item);
        } else {
            player.getTuningParts().add((TuningPart) item);
        }
        player.getItems().add(item);
        player.setMoney(player.getMoney() - item.getCost());
        return true;
    }

    /**
     * Sells an item and removes it from the player's owned items.
     *
     * @param item the item to sell
     */
    public void sellItem(Item item) {
        if (item instanceof Car) {
            ArrayList<Car> cars = player.getCars();
            if (player.getActiveCar() == item) {
                player.setActiveCar(cars.size() > 1 ? cars.get(cars.size() - 2) : null);
            }
            if (!cars.remove((Car) item)) throw new IllegalArgumentException("Must own item to sell it");
        } else {
            if (!player.getTuningParts().remove((TuningPart) item))
                throw new IllegalArgumentException("Must own item to sell it");
        }
        player.getItems().remove(item);
        player.setMoney(player.getMoney() + item.getSellPrice());
    }

    /**
     * Populates the shop's car list with everything for sale
     *
     * @param cars an <code>ObservableList</code>
     */
    public void populateCars(ObservableList<Car> cars) {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = (Car) DiskService.readFromDisk(CARS_PATH + filename);
            cars.add(c);
        }
        cars.sort(Comparator.comparingInt(Car::getCost));
    }

    /**
     * Populates the shop's tuning part list with everything for sale
     *
     * @param tuningParts an <code>ObservableList</code>
     */
    public void populateTuningParts(ObservableList<TuningPart> tuningParts) {
        File dir = new File(PARTS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            TuningPart tp = (TuningPart) DiskService.readFromDisk(PARTS_PATH + filename);
            tuningParts.add(tp);
        }
        tuningParts.sort(Comparator.comparingInt(TuningPart::getCost));
    }
}
