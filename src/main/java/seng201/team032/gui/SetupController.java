package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

/**
 * Controller for the setup window (setup.fxml)
 * @author jan169
 */
public class SetupController {
    @FXML
    private TextField textName;

    @FXML
    private Slider sliderSeasonLength;

    /**
     * Prints debug info for now
     */
    @FXML
    public void onClick() {
        System.out.printf("Name: %s\n", textName.getText());
        System.out.printf("Season length: %d\n", (int)sliderSeasonLength.getValue());
    }

    public void initialize() {
        System.out.println("Hello from setup window");
    }
}
