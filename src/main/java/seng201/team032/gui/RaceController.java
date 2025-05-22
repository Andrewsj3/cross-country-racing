package seng201.team032.gui;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import seng201.team032.models.Car;
import seng201.team032.models.Race;
import seng201.team032.models.Route;
import seng201.team032.services.RaceService;

import java.util.function.Consumer;

/**
 * Controller for the actual racing UI (main_race.fxml).
 */
public class RaceController extends WindowController {
    /**
     * All game logic gets delegated here.
     */
    private RaceService raceService;

    /**
     * The selected race.
     */
    private Race race;

    /**
     * Keeps track of how much time has passed.
     */
    private long time;

    /**
     * The timer that controls how often the game 'ticks'.
     */
    private AnimationTimer timer;

    @FXML
    private Canvas canvas;
    @FXML
    private ListView<String> listView;
    @FXML
    private Label labelTime;
    @FXML
    private Label labelRange;

    private final Image spriteFuelStop = new Image(getClass().getResourceAsStream("/sprites/fuelstop.png"));

    /**
     * Creates and configures a new RaceService
     *
     * @param race The race selected by the player
     */
    public void init(Race race) {
        this.race = race;
        raceService = new RaceService(race, getPlayer());
        raceService.setOnFinished(() -> {
            timer.stop();
            getGameApplication().goToMain();
        });
        raceService.setOnUpdate(this::update);
        raceService.setOnEvent(this::onEvent);
        getGameApplication().getStage().setOnCloseRequest(windowEvent -> stopRace());
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (now - time >= RaceService.TICK_NS) {
                    time = now;
                    raceService.mainLoop();
                }
            }
        };
        timer.start();
    }

    /**
     * Displays the current progress of each car, with both text and graphics
     */
    private void update() {
        int time = raceService.getMinutesElapsed();
        int hours = time / 60;
        int mins = time % 60;
        labelTime.setText(String.format("Time: %02d:%02d", hours, mins));
        double rangeRemaining = Math.max(getPlayer().getActiveCar().getRangeRemaining() / 1000, 0);
        // Fix visual bug where range would display as negative when car runs out of fuel
        labelRange.setText(String.format("Range: %.0f km", rangeRemaining));
        drawCars();
        listView.getItems().clear();
        int i = 0;
        for (Car car : raceService.getCarStandings()) {
            String text = String.format("%s: Finished at #%d", car.name, i + 1);
            listView.getItems().add(text);
            i++;
        }
        for (Car car : raceService.getSortedCars()) {
            String text = String.format("%s: %.1fkm / %.0fkm (%.1f%%)\n",
                    car.name + (car == getPlayer().getActiveCar() ? " (You)" : ""),
                    car.getTotalDistanceTravelled() / 1000, car.getSelectedRoute().getDistance(),
                    car.getRacePercentage());
            listView.getItems().add(text);
        }
    }

    /**
     * Visually displays the current progress of each car still racing
     */
    private void drawCars() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setFill(Color.BLACK);
        gc.setStroke(Color.BLACK);
        double spacing = (canvas.getHeight() - 20) / race.getRoutes().size();
        double left = 0.4 * canvas.getWidth();
        double w = canvas.getWidth() - left - 10;
        double y = 5;
        double x;
        for (Route route : race.getRoutes()) {
            gc.setLineWidth(0.5);
            gc.strokeText(route.getName(), 5, y + 8);
            gc.setLineWidth(1);
            gc.strokeLine(left + 5, y + 5, left + 5 + w, y + 5);
            for (double fuelStop : route.getFuelStops()) {
                gc.drawImage(spriteFuelStop, left + 5 + (w - 8) * fuelStop / route.getDistance() - 4, y - 4);
            }
            y += spacing;
        }
        for (int i = raceService.getSortedCars().size() - 1; i >= 0; i--) {
            Car car = raceService.getSortedCars().get(i);
            y = 5 + spacing * race.getRoutes().indexOf(car.getSelectedRoute());
            x = left + 5 + (w - 10) * (car.getTotalDistanceTravelled() / (car.getSelectedRoute().getDistance() * 1000));
            if (car == getPlayer().getActiveCar()) {
                gc.setFill(Color.BLUE);
            } else {
                gc.setFill(Color.BLACK);
            }
            gc.fillOval(x, y, 10, 10);
        }
    }

    /**
     * Creates an Alert whenever an event occurs in-game
     *
     * @param text         text to be displayed in Alert window
     * @param onChoiceMade null if event is fatal, otherwise the event that happens after player has made a choice
     */
    private void onEvent(String text, Consumer<Boolean> onChoiceMade) {
        Alert alert = onChoiceMade == null ? new Alert(Alert.AlertType.INFORMATION, text, ButtonType.OK) : new Alert(
                Alert.AlertType.INFORMATION, text, ButtonType.YES, ButtonType.NO);
        timer.stop();
        alert.setOnHidden(dialogEvent -> {
            ButtonType result = alert.getResult();
            if (onChoiceMade != null) {
                onChoiceMade.accept(result == ButtonType.YES);
                timer.start();  // only resume race if event isn't fatal
            } else {
                raceService.stopRace();
            }
        });
        alert.show();
    }

    /**
     * Stops the race immediately
     */
    @FXML
    public void stopRace() {
        raceService.stopRace();
    }

    /**
     * Method called when the radio button is pressed to toggle whether the player will pit at the next fuel stop
     */
    @FXML
    public void toggleShouldPit() {
        raceService.toggleShouldPit();
    }
}
