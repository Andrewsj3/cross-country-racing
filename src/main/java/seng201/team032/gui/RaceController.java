package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team032.models.Race;
import seng201.team032.services.RaceService;

/**
 * Controller responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceController extends WindowController {
    RaceService raceService;
    @FXML
    private Button buttonStop;

    public void init(Race race) {
        raceService = new RaceService(race, getPlayer(), getGameApplication()::goToMain);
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
