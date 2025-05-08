package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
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

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        //debuggingStuff();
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
    }

    private void debuggingStuff() {
        Player player = getPlayer();
        if (!getPlayer().getCars().isEmpty())
            return;
        CarStats baseStats = new CarStats(150, 5, 80, 300);
        CarStats maxStats = new CarStats(200, 8.5, 92, 340);
        player.getCars().retainAll(new ArrayList<Car>());
        player.getTuningParts().retainAll(new ArrayList<TuningPart>());
        player.getCars().add(new Car("Nissan Leaf", 10, baseStats, maxStats));
        player.setActiveCar(player.getCars().getFirst());
        player.getTuningParts().add(new TuningPart(
                "Some tuning part", 10, "Interesting description",
                new CarStats(70, 2, -5, 0)
        ));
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

    public void upgrade() {
        Car car = listViewCars.getSelectionModel().getSelectedItem();
        if (car != null)
            getGameApplication().goToUpgrade(car);
    }
}
