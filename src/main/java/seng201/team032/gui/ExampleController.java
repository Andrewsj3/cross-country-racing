package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.TuningPart;

public class ExampleController extends WindowController {
    @FXML
    ListView<Object> listViewOwned;
    @FXML
    CarStatsController statsSelectedController;
    @FXML
    CarStatsController statsCompareController;

    @Override
    public void init() {
        CarStats stats = new CarStats(150, 5, 80, 300);
        listViewOwned.getItems().addAll(
                new Car("Nissan Leaf", 10, stats, stats),
                new TuningPart("Some tuning part", 10, "Interesting description",
                        new CarStats(50, 0, 0, 0))
        );
        listViewOwned.getSelectionModel().select(0);
        /*
         * Show the stats of the currently selected item
         */
        statsSelectedController.itemProperty().bind(listViewOwned.getSelectionModel().selectedItemProperty());
        /*
         * Comparing two sets of stats (for use in upgrading)
         */
        statsCompareController.carStats1Property().set(stats);
        statsCompareController.carStats2Property().set(new CarStats(220, 7, 77, 300));
    }


    public void goToShop() {
        this.getGameApplication().goToShop();
    }

    public void goToMain() {
        this.getGameApplication().goToMain();
    }
}
