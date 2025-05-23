package seng201.team032.gui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import seng201.team032.models.Car;
import seng201.team032.models.Player;

import java.text.DecimalFormat;
import java.util.ArrayList;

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
        labelStatus.setText(player.getName() + "\n$" + String.format("%,d",
                player.getMoney()) + "\n" + (car != null ? car.name : "No car"));
        labelRaceCount.setText(String.format("Race %d/%d",
                Math.min(player.getRaceNumber(), player.getSeasonLength()),
                player.getSeasonLength()));
        buttonRace.setDisable(car == null);
        if (player.getRaceNumber() > player.getSeasonLength() || player.getNetWorth() < 3000) {
            // > instead of >= since raceNumber starts at 1
            // 3000 is the cost of the cheapest car in the shop
            Platform.runLater(this::endGame);  // we also need to wait for main UI to load otherwise this doesn't work
        }
    }

    /**
     * When the game ends, display an Alert that summarizes the player's achievements
     */
    @FXML
    public void endGame() {
        Player player = getPlayer();
        DecimalFormat df = new DecimalFormat("$##,###");
        ArrayList<Integer> placings = player.getPlacings();
        String alertString = String.format("""
                        You have completed Cross Country Racing!
                        Name: %s
                        Season length: %d
                        Races successfully completed: %d/%d
                        Average placing: %.2f
                        Total prize money: %s""", player.getName(), player.getSeasonLength(),
                player.getSuccessfulRaces(),
                player.getSeasonLength(), placings.stream().reduce(0, Integer::sum) / (double) placings.size(),
                df.format(player.getTotalPrizeMoney()));
        Alert alert = new Alert(Alert.AlertType.INFORMATION, alertString, ButtonType.OK);
        alert.showAndWait();
        quitApplication();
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
