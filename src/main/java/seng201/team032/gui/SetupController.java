package seng201.team032.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import seng201.team032.models.Difficulty;
import seng201.team032.models.NameException;
import seng201.team032.models.Player;

/**
 * Controller for the setup window (setup.fxml)
 *
 * @author jan169
 */
public class SetupController extends WindowController {
    @FXML
    private Label labelNameError;

    @FXML
    private TextField textName;

    @FXML
    private Slider sliderSeasonLength;

    @FXML
    private ComboBox<Difficulty> comboBoxDifficulty;

    ObservableList<Difficulty> difficulties;

    /**
     * Attempts to set the player's name, desired season length, and difficulty. On success, goes to the main screen
     */
    @FXML
    public void onClick() {
        try {
            Player player = getPlayer();
            player.setName(textName.getText());
            player.setSeasonLength((int) sliderSeasonLength.getValue());
            player.setDifficulty(comboBoxDifficulty.getValue());
            getGameApplication().goToMain();
        } catch (NameException e) {
            labelNameError.setText(e.getMessage());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Player.setSeasonLength should not be able to throw an error here");
        }
    }

    /**
     * Used to initialize the combo box since it can't be done in Scene Builder
     */
    @Override
    public void init() {
        difficulties = FXCollections.observableArrayList(Difficulty.Normal, Difficulty.Hard);
        comboBoxDifficulty.setItems(difficulties);
        comboBoxDifficulty.getSelectionModel().select(Difficulty.Normal);
    }
}
