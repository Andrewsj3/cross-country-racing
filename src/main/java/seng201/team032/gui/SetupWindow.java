package seng201.team032.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SetupWindow extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader baseLoader = new FXMLLoader(getClass().getResource("/fxml/setup.fxml"));
        Parent root = baseLoader.load();

        stage.setTitle("Setup");
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public static void launchWrapper(String[] args) {
        launch(args);
    }
}
