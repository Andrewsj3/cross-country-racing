package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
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
            drawCars();
        });
        getGameApplication().getStage().setOnCloseRequest(windowEvent -> stopRace());
        buttonStop.setOnAction(actionEvent -> stopRace());
    }

    private void drawCars() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setFill(Color.BLACK);
        gc.setStroke(Color.BLACK);
        double y = 5;
        double x;
        double left = 0.5 * canvas.getWidth();
        double w = canvas.getWidth() - left - 10;
        int finished = raceService.getCarStandings().size();
        int numCars = finished + raceService.getSortedCars().size();
        double spacing = (canvas.getHeight() - 20)/(numCars - 1);
        for (int i = 0; i < numCars; i++) {
            Car car;
            String text;
            if (i < finished) {
                car = raceService.getCarStandings().get(i);
                text = String.format(
                        "%s: Finished at #%d", car.name, i + 1
                );
            } else {
                car = raceService.getSortedCars().get(i - finished);
                text = String.format(
                        "%s: %.0fm / %.0fm (%.1f%%)\n",
                        car.name + (car == getPlayer().getActiveCar() ? " (You)" : ""),
                        car.getTotalDistanceTravelled(),
                        car.getSelectedRoute().getDistance() * 1000,
                        car.getRacePercentage()
                );
            }
            gc.setLineWidth(0.5);
            gc.strokeText(text, 5, y + 8);
            x = left + 5 + (w - 10) * (car.getTotalDistanceTravelled()/(car.getSelectedRoute().getDistance()*1000));
            gc.setLineWidth(1);
            gc.strokeLine(left + 5, y + 5, left + 5 + w, y + 5);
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
