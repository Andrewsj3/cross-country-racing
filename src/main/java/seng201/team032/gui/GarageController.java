package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;

import java.util.ArrayList;

/**
 * Controller for the garage window (garage.fxml).
 * @author jkr81
 */
public class GarageController extends WindowController {
    @FXML
    private ListView<Car> listViewCars;
    @FXML
    private ListView<TuningPart> listViewTuningParts;
    @FXML
    private ItemDisplayController itemSelectedCarController;
    @FXML
    private ItemDisplayController itemSelectedTuningPartController;
    @FXML
    private Button buttonActive;
    @FXML
    private Button buttonUpgrade;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        listViewCars.setItems(FXCollections.observableList(getPlayer().getCars()));
        listViewTuningParts.setItems(FXCollections.observableList(getPlayer().getTuningParts()));
        itemSelectedCarController.itemProperty().bind(listViewCars.getSelectionModel().selectedItemProperty());
        itemSelectedTuningPartController.itemProperty().bind(listViewTuningParts.getSelectionModel().selectedItemProperty());
        listViewCars.setCellFactory(new Callback<ListView<Car>, ListCell<Car>>() {
            @Override
            public ListCell<Car> call(ListView<Car> carListView) {
                return new ListCell<>() {
                    protected void updateItem(Car item, boolean empty) {
                        super.updateItem(item, empty);
                        if (item == null) {
                            setText("");
                            setStyle("");
                            return;
                        }
                        boolean isActive = item == getPlayer().getActiveCar();
                        setText(item.name + (isActive ? " (Active)" : ""));
                        setStyle(isActive ? "-fx-font-weight: bold" : "");
                    }
                };
            }
        });
        if (!getPlayer().getCars().isEmpty()) {
            listViewCars.getSelectionModel().select(0);
        } else {
            buttonActive.setDisable(true);
            buttonUpgrade.setDisable(true);
        }
        if (!getPlayer().getTuningParts().isEmpty()) {
            listViewTuningParts.getSelectionModel().select(0);
        }
    }

    /**
     * Goes from the garage to the shop.
     */
    public void goToShop() {
        this.getGameApplication().goToShop();
    }

    /**
     * Goes from the garage to the main screen.
     */
    public void goToMain() {
        this.getGameApplication().goToMain();
    }

    /**
     * Makes the selected car active.
     */
    public void makeActive() {
        Car car = listViewCars.getSelectionModel().getSelectedItem();
        getPlayer().setActiveCar(car);
        listViewCars.refresh();
    }

    /**
     * Gets the currently active car and goes to the upgrade screen
     */
    public void upgrade() {
        Car car = listViewCars.getSelectionModel().getSelectedItem();
        if (car != null)
            getGameApplication().goToUpgrade(car);
    }
}
