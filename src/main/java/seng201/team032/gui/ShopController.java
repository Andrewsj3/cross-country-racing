package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.beans.binding.Bindings;
import seng201.team032.models.Player;

/**
 * Controller for the shop window (shop.fxml).
 * @author jkr81
 */
public class ShopController extends WindowController {
    @FXML
    private Label labelMoney;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        Player player = getPlayer();
        labelMoney.textProperty().bind(Bindings.concat("Money: $",
                player.moneyProperty().asString("%,d")));
    }

    /**
     * Goes from the shop to the garage.
     */
    @FXML
    public void goToGarage() {
        this.getGameApplication().goToGarage();
    }

    /**
     * Goes from the shop to the main screen.
     */
    @FXML
    public void goToMain() {
        this.getGameApplication().goToMain();
    }
}
