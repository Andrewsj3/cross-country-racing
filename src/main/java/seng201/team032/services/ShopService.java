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

public class ShopService {
    Player player;

    public ShopService(Player player) {
        this.player = player;
    }

    public boolean purchaseItem(Item item) {
        if (item.getCost() > player.getMoney()) {
            return false;
        }
        if (item instanceof Car) {
            player.getCars().add((Car)item);
            player.setActiveCar((Car)item);
        } else {
            player.getTuningParts().add((TuningPart)item);
        }
        player.getItems().add(item);
        player.setMoney(player.getMoney() - item.getCost());
        return true;
    }

    public void sellItem(Item item) {
        if (item instanceof Car) {
            ArrayList<Car> cars = player.getCars();
            if (player.getActiveCar() == item) {
                player.setActiveCar(cars.size() > 1 ? cars.get(cars.size() - 2) : null);
            }
            if (!cars.remove((Car)item))
                throw new IllegalArgumentException("Must own item to sell it");
        } else {
            if (!player.getTuningParts().remove((TuningPart)item))
                throw new IllegalArgumentException("Must own item to sell it");
        }
        player.getItems().remove(item);
        player.setMoney(player.getMoney() + item.getSellPrice());
    }

    public void populateCars(ObservableList<Car> cars) {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = Car.readFromDisk(CARS_PATH + filename);
            cars.add(c);
        }
        cars.sort(Comparator.comparingInt(Car::getCost));
    }

    public void populateTuningParts(ObservableList<TuningPart> tuningParts) {
        File dir = new File(PARTS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            TuningPart tp = TuningPart.readFromDisk(PARTS_PATH + filename);
            tuningParts.add(tp);
        }
        tuningParts.sort(Comparator.comparingInt(TuningPart::getCost));
    }
}
