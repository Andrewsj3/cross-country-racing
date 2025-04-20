package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team032.models.NameException;
import seng201.team032.models.Player;

/**
 * Controller for the setup window (setup.fxml)
 * @author jan169
 */
public class SetupController extends Controller {
    @FXML
    private Label labelNameError;

    @FXML
    private TextField textName;

    @FXML
    private Slider sliderSeasonLength;

    /**
     * Attempts to set the player's name and desired season length. On success, goes to the shop screen
     */
    @FXML
    public void onClick() {
        try {
            Player player = getPlayer();
            player.setName(textName.getText());
            player.setSeasonLength((int)sliderSeasonLength.getValue());
            getGameApplication().setWindow(getClass().getResource("/fxml/main.fxml"));
        } catch (NameException e) {
            labelNameError.setText(e.getMessage());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Player.setSeasonLength should not be able to throw an error here");
        }
    }

    public void initialize() {
        System.out.println("Hello from setup window");
    }
}
