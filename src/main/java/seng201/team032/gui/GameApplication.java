package seng201.team032.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team032.models.Car;
import seng201.team032.models.Player;
import seng201.team032.models.Race;

import java.io.IOException;
import java.net.URL;
import java.util.Random;
import java.util.function.Consumer;

/**
 * Entire game user interface.
 *
 * @author jkr81
 */
public class GameApplication extends Application {
    private final Player player = new Player();
    private final Random rand = new Random();
    private Stage stage;

    /**
     * Launches the FXML application, this must be called from another class (in this case App.java) otherwise JavaFX
     * errors out and does not run
     *
     * @param args command line arguments
     */
    public static void launchWrapper(String[] args) {
        launch(args);
    }

    /**
     * Opens the GUI, starting at the setup window.
     *
     * @param stage the stage
     */
    @Override
    public void start(Stage stage) {
        this.stage = stage;
        setWindow(getClass().getResource("/fxml/setup.fxml"));
    }

    /**
     * Gets the player for this game.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Goes to the main window.
     */
    public void goToMain() {
        setWindow(getClass().getResource("/fxml/main.fxml"));
    }

    /**
     * Goes to the shop window.
     */
    public void goToShop() {
        setWindow(getClass().getResource("/fxml/shop.fxml"));
    }

    /**
     * Goes to the garage window.
     */
    public void goToGarage() {
        setWindow(getClass().getResource("/fxml/garage.fxml"));
    }

    /**
     * Goes to the race selection screen.
     */
    public void goToRace() {
        setWindow(getClass().getResource("/fxml/pre_race.fxml"));
    }

    /**
     * Goes to the route selection screen.
     */
    public void goToRouteSelect() {
        setWindow(getClass().getResource("/fxml/route_select.fxml"));
    }

    /**
     * Goes to the racing display screen.
     */
    public void goToMainRace(Race race) {
        setWindow(getClass().getResource("/fxml/main_race.fxml"), controller -> {
            ((RaceController) controller).init(race);
        });
    }

    /**
     * Goes to the upgrade screen.
     */
    public void goToUpgrade(Car car) {
        setWindow(getClass().getResource("/fxml/upgrade.fxml"), controller -> {
            ((UpgradeController) controller).init(car);
        });
    }

    /**
     * Gets the stage.
     *
     * @return The main application's stage
     */
    public Stage getStage() {
        return stage;
    }


    /**
     * Goes to a specified window.
     *
     * @param fxmlUrl a URL specifying the FXML file
     */
    private void setWindow(URL fxmlUrl) {
        setWindow(fxmlUrl, WindowController::init);
    }

    /**
     * Goes to a specified window.
     *
     * @param fxmlUrl a URL specifying the FXML file
     * @param init    method reference so the window can be passed data
     */
    private void setWindow(URL fxmlUrl, Consumer<WindowController> init) {
        try {
            FXMLLoader baseLoader = new FXMLLoader(fxmlUrl);
            Parent root = baseLoader.load();

            WindowController baseController = baseLoader.getController();
            baseController.setGameApplication(this);
            init.accept(baseController);

            stage.setTitle("SENG201 Example App");
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public int randInt(int low, int high) {
        return rand.nextInt((high - low) + 1) + low;
    }

    public double randDouble(double low, double high) {
        return rand.nextDouble((high - low) + 1) + low;
    }
}
