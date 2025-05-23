package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import seng201.team032.models.Car;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;

import java.util.HashSet;

/**
 * Controller for the upgrade window (upgrade.fxml).
 *
 * @author jkr81
 */
public class UpgradeController extends WindowController {
    @FXML
    private ItemDisplayController itemDisplayController;
    @FXML
    private ListView<TuningPart> listViewAvailable;
    @FXML
    private ListView<TuningPart> listViewInstalled;

    private Car car;

    /**
     * Initializes the upgrade window.
     *
     * @param car the car to be upgraded
     */
    public void init(Car car) {
        this.car = car;
        listViewInstalled.getItems().addAll(car.getTuningParts());
        for (TuningPart tp : getPlayer().getTuningParts())
            if (!listViewAvailable.getItems().contains(tp) && !car.getTuningParts().contains(tp))
                listViewAvailable.getItems().add(tp);
        itemDisplayController.itemProperty().set(car);
        itemDisplayController.newItemProperty().set(upgradedCar());
    }

    /**
     * Moves the selected tuning part to the "Installed" list.
     */
    public void installPart() {
        TuningPart tp = listViewAvailable.getSelectionModel().getSelectedItem();
        if (tp != null) {
            listViewInstalled.getItems().add(tp);
            listViewAvailable.getItems().remove(tp);
        }
        itemDisplayController.newItemProperty().set(upgradedCar());
    }

    /**
     * Moves the selected tuning part to the "Available" list.
     */
    public void removePart() {
        TuningPart tp = listViewInstalled.getSelectionModel().getSelectedItem();
        if (tp != null) {
            listViewAvailable.getItems().add(tp);
            listViewInstalled.getItems().remove(tp);
        }
        itemDisplayController.newItemProperty().set(upgradedCar());
    }

    /**
     * Returns a Car instance reflecting changes made but not applied.
     *
     * @return a car
     */
    private Car upgradedCar() {
        Car newCar = new Car(car.name, car.cost, car.getBaseStats(), car.getMaxCarStats());
        for (TuningPart tp : listViewInstalled.getItems())
            newCar.addTuningPart(tp);
        return newCar;
    }

    /**
     * Applies the changes made and returns to the garage.
     */
    public void accept() {
        Player player = getPlayer();
        HashSet<TuningPart> oldParts = new HashSet<>(car.getTuningParts());
        for (TuningPart tp : oldParts) {
            car.removeTuningPart(tp);
            player.getTuningParts().add(tp);
            player.getItems().add(tp);
        }
        for (TuningPart tp : listViewInstalled.getItems()) {
            car.addTuningPart(tp);
            player.getTuningParts().remove(tp);
            player.getItems().remove(tp);
        }
        getGameApplication().goToGarage();
    }

    /**
     * Forgets the changes made and returns to the garage.
     */
    public void cancel() {
        getGameApplication().goToGarage();
    }
}
