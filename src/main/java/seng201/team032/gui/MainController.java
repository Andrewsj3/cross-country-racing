package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import seng201.team032.models.Player;
import javafx.beans.binding.Bindings;

/**
 * Controller for the main.fxml window
 * @author seng201 teaching team
 */
public class MainController extends Controller {

    @FXML
    private Label statusLabel;

    public void init() {
        Player player = getPlayer();
        statusLabel.textProperty().bind(Bindings.concat(player.getName(), "\n$",
                player.moneyProperty().asString("%,d")));
    }

    public void goShop() {
        getGameApplication().setWindow(getClass().getResource("/fxml/shop.fxml"));
    }

    public void goGarage() {
    }

    public void goRace() {
    }
}
