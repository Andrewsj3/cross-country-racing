package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import seng201.team032.models.Car;
import seng201.team032.models.Race;
import seng201.team032.services.RaceService;

/**
 * Controller for the actual racing UI (main_race.fxml).
 */
public class RaceController extends WindowController {
    RaceService raceService;
    @FXML
    private Button buttonStop;
    @FXML
    private VBox vbox;
    @FXML
    private Canvas canvas;

    public void init(Race race) {
        raceService = new RaceService(race, getPlayer());
        raceService.setOnFinished(getGameApplication()::goToMain);
        raceService.setOnUpdate(() -> {
            vbox.getChildren().clear();
            for (int i = 0; i < raceService.getCarStandings().size(); i++) {
                vbox.getChildren().add(new Label(String.format(
                        "%s: Finished at #%d", raceService.getCarStandings().get(i), i + 1
                )));
            }
            for (Car c : raceService.getSortedCars()) {
                vbox.getChildren().add(new Label(String.format(
                        "%s: %.0fm / %.0fm (%.1f%%)\n",
                        c.name + (c == getPlayer().getActiveCar() ? " (You)" : ""),
                        c.getTotalDistanceTravelled(),
                        c.getSelectedRoute().getDistance() * 1000,
                        c.getRacePercentage()
                )));
            }
            drawCars();
        });
        getGameApplication().getStage().setOnCloseRequest(windowEvent -> stopRace());
        buttonStop.setOnAction(actionEvent -> stopRace());
    }

    private void drawCars() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setFill(Color.WHITE);
        gc.setStroke(Color.WHITE);
        int y = 5;
        double x;
        double w = canvas.getWidth() - 10;
        int numCars = raceService.getCarStandings().size() + raceService.getSortedCars().size();
        double spacing = (canvas.getHeight() - 20)/(numCars - 1);
        for (Car c : raceService.getCarStandings()) {
            x = 5 + (w - 10) * (c.getTotalDistanceTravelled()/(c.getSelectedRoute().getDistance()*1000));
            gc.strokeLine(5, y + 5, w + 5, y + 5);
            gc.fillOval(x, y, 10, 10);
            y += spacing;
        }
        for (Car c : raceService.getSortedCars()) {
            x = 5 + (w - 10) * (c.getTotalDistanceTravelled()/(c.getSelectedRoute().getDistance()*1000));
            gc.strokeLine(5, y + 5, w + 5, y + 5);
            gc.fillOval(x, y, 10, 10);
            y += spacing;
        }
    }

    @FXML
    public void stopRace() {
        raceService.stopRace();
    }

    @FXML
    public void toggleShouldPit() {
        raceService.toggleShouldPit();
    }
}
