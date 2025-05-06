package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import seng201.team032.models.Player;
import javafx.beans.binding.Bindings;

/**
 * Controller for the main.fxml window
 * @author seng201 teaching team
 */
public class MainController extends WindowController {

    @FXML
    private Label labelStatus;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        Player player = getPlayer();
        labelStatus.textProperty().bind(Bindings.concat(player.getName(), "\n$",
                player.moneyProperty().asString("%,d")));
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
        getGameApplication().goToRace();
    }
}
