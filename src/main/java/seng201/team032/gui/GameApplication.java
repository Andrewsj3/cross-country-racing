package seng201.team032.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

import seng201.team032.models.Player;

public class GameApplication extends Application {
    private Stage stage;
    private final Player player = new Player();

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        setWindow(getClass().getResource("/fxml/setup.fxml"));
    }

    public static void launchWrapper(String[] args) {
        launch(args);
    }

    public Player getPlayer() {
        return player;
    }

    public void setWindow(URL fxmlUrl) {
        try {
            FXMLLoader baseLoader = new FXMLLoader(fxmlUrl);
            Parent root = baseLoader.load();

            Controller baseController = baseLoader.getController();
            baseController.setGameApplication(this);
            baseController.init();

            stage.setTitle("SENG201 Example App");
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
