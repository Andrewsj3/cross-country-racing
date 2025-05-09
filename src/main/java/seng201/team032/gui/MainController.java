package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team032.models.Car;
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
    private Label labelRaceCount;
    @FXML
    private Button buttonRace;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        Player player = getPlayer();
        Car car = player.getActiveCar();
        labelStatus.setText(
                player.getName()
                + "\n$" + String.format("%,d", player.getMoney())
                + "\n" + (car != null ? car.name : "No car")
        );
        labelRaceCount.setText("Race 1/" + player.getSeasonLength());
        buttonRace.setDisable(car == null);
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
