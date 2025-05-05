package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.Item;
import seng201.team032.models.TuningPart;

public class ExampleController extends WindowController {
    @FXML
    ListView<Item> listViewOwned;
    @FXML
    ItemDisplayController itemSelectedController;
    @FXML
    ItemDisplayController itemCompareController;

    @Override
    public void init() {
        CarStats baseStats = new CarStats(150, 5, 80, 300);
        CarStats maxStats = new CarStats(200, 8.5, 92, 340);
        listViewOwned.getItems().addAll(
                new Car("Nissan Leaf", 10, baseStats, maxStats),
                new TuningPart("Some tuning part", 10, "Interesting description",
                        new CarStats(50, 0, 0, 0))
        );
        listViewOwned.getSelectionModel().select(0);
        /*
         * Show the stats of the currently selected item
         */
        itemSelectedController.itemProperty().bind(listViewOwned.getSelectionModel().selectedItemProperty());
        /*
         * Comparing two sets of stats (for use in upgrading)
         */
        itemCompareController.itemProperty().set(new Car("Nissan Leaf", 10, baseStats, maxStats));
        itemCompareController.differenceProperty().set(new CarStats(70, 2, -3, 0));
    }


    public void goToShop() {
        this.getGameApplication().goToShop();
    }

    public void goToMain() {
        this.getGameApplication().goToMain();
    }
}
