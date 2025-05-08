package seng201.team032.gui;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team032.models.Player;

/**
 * Controller for the main.fxml window
 *
 * @author seng201 teaching team
 */
public class MainController extends WindowController {

    @FXML
    private Label labelStatus;
    @FXML
    private Label labelError;
    @FXML
    private Label labelRaceCount;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        Player player = getPlayer();
        labelStatus.textProperty()
                .bind(Bindings.concat(player.getName(), "\n$", player.moneyProperty().asString("%,d")));
        labelRaceCount.setText("Race 1/" + player.getSeasonLength());
    }

    /**
     * Method for the "Garage" button.
     */
    @FXML
    public void goToGarage() {
        getGameApplication().goToGarage();
    }

    /**
     * Method for the "Shop" button.
     */
    @FXML
    public void goToShop() {
        getGameApplication().goToShop();
    }

    /**
     * Exits the application.
     */
    @FXML
    public void quitApplication() {
        this.getGameApplication().getStage().close();
    }

    /**
     * Method for the "Race" button.
     */
    @FXML
    public void goRace() {
        if (!getPlayer().getCars().isEmpty()) {
            labelError.setText("");
            getGameApplication().goToRace();
        } else {
            labelError.setText("You need a car to race with!");
        }
    }
}
