package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import seng201.team032.models.Car;
import seng201.team032.models.Race;
import seng201.team032.services.RaceService;

/**
 * Controller responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceController extends WindowController {
    RaceService raceService;
    @FXML
    private Button buttonStop;
    @FXML
    private VBox vbox;

    public void init(Race race) {
        raceService = new RaceService(race, getPlayer());
        raceService.setOnFinished(getGameApplication()::goToMainRace);
        raceService.setOnUpdate(() -> {
            vbox.getChildren().clear();
            for (int i = 0; i < raceService.getCarStandings().size(); i++) {
                vbox.getChildren().add(new Label(String.format(
                        "%s: Finished at #%d", raceService.getCarStandings().get(i), i + 1
                )));
            }
            for (Car c : raceService.getSortedCars()) {
                vbox.getChildren().add(new Label(String.format(
                        "%s: %.0fm / %.0fm (%.1f%%)\n",
                        c.name + (c == getPlayer().getActiveCar() ? " (You)" : ""),
                        c.getTotalDistanceTravelled(),
                        c.getSelectedRoute().getDistance() * 1000,
                        c.getRacePercentage()
                )));
            }
        });
        getGameApplication().getStage().setOnCloseRequest(windowEvent -> stopRace());
        buttonStop.setOnAction(actionEvent -> stopRace());
    }

    @FXML
    public void stopRace() {
        raceService.stopRace();
    }

    @FXML
    public void toggleShouldPit() {
        raceService.toggleShouldPit();
    }
}
