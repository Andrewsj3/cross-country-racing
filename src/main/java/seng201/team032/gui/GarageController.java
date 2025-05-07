package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import seng201.team032.models.Car;

/**
 * Controller for the garage window (garage.fxml).
 * @author jkr81
 */
public class GarageController extends WindowController {
    @FXML
    ListView<Car> listViewOwned;

    @Override
    public void init() {
        listViewOwned.setItems(FXCollections.observableList(getPlayer().getCars()));
    }


    public void goToShop() {
        this.getGameApplication().goToShop();
    }

    public void goToMain() {
        this.getGameApplication().goToMain();
    }
}
