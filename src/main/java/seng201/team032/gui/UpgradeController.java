package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import seng201.team032.models.Car;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;

import java.util.HashSet;


public class UpgradeController extends WindowController {
    @FXML
    private ItemDisplayController itemDisplayController;
    @FXML
    private ListView<TuningPart> listViewAvailable;
    @FXML
    private ListView<TuningPart> listViewInstalled;

    private Car car;

    public void init(Car car) {
        this.car = car;
        listViewAvailable.getItems().addAll(getPlayer().getTuningParts());
        listViewInstalled.getItems().addAll(car.getTuningParts());
        itemDisplayController.itemProperty().set(car);
        itemDisplayController.newItemProperty().set(upgradedCar());
    }

    public void installPart() {
        TuningPart tp = listViewAvailable.getSelectionModel().getSelectedItem();
        if (tp != null) {
            listViewInstalled.getItems().add(tp);
            listViewAvailable.getItems().remove(tp);
        }
        itemDisplayController.newItemProperty().set(upgradedCar());
    }

    public void removePart() {
        TuningPart tp = listViewInstalled.getSelectionModel().getSelectedItem();
        if (tp != null) {
            listViewAvailable.getItems().add(tp);
            listViewInstalled.getItems().remove(tp);
        }
        itemDisplayController.newItemProperty().set(upgradedCar());
    }

    private Car upgradedCar() {
        Car newCar = new Car(car.name, car.cost, car.getBaseStats(), car.getMaxCarStats());
        for (TuningPart tp : listViewInstalled.getItems())
            newCar.addTuningPart(tp);
        return newCar;
    }

    public void accept() {
        Player player = getPlayer();
        HashSet<TuningPart> oldParts = (HashSet<TuningPart>) car.getTuningParts().clone();
        for (TuningPart tp : oldParts) {
            car.removeTuningPart(tp);
            player.getTuningParts().add(tp);
        }
        for (TuningPart tp : listViewInstalled.getItems()) {
            car.addTuningPart(tp);
            player.getTuningParts().remove(tp);
        }
        getGameApplication().goToGarage();
    }

    public void cancel() {
        getGameApplication().goToGarage();
    }
}
