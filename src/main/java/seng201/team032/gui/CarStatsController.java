package seng201.team032.gui;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.TuningPart;

import java.util.function.Function;

/*
 * Object should not be used for item -- can clean up by having some interface
 * or superclass of Car and TuningPart
 *
 * At present has labels for name/description -- get rid of those labels and
 * they just go in the containing window, or decide that we want the name
 * etc. shown in this place in e.g. the upgrade window and they stay in here?
 */
public class CarStatsController {
    private ObjectProperty<Object> item;
    private ObjectProperty<CarStats> difference;

    @FXML
    private Label labelName;
    @FXML
    private Label labelTuningPart;
    // When upgrading a car, it would be good to show which tuning part the player has selected, although I have to
    // figure out a way to only make it show when upgrading a car
    @FXML
    private Label labelDescription;
    @FXML
    private Label labelSpeed;
    @FXML
    private Label labelHandling;
    @FXML
    private Label labelReliability;
    @FXML
    private Label labelMaxRange;

    public CarStatsController() {
        item = new SimpleObjectProperty<>();
        difference = new SimpleObjectProperty<>();
        item.subscribe(this::display);
        difference.subscribe(this::display);
    }

    public void initialize() {
        display();
    }

    private void display() {
        if (item.get() instanceof Car) {
            labelName.setText(((Car) item.get()).name);
        } else if (item.get() instanceof TuningPart) {
            labelName.setText(((TuningPart) item.get()).name());
            labelDescription.setText(((TuningPart) item.get()).description());
        }
        displayStat(labelSpeed, "%.0f km/h", Car::getSpeed, CarStats::getSpeed);
        displayStat(labelHandling, "%.0f/10", Car::getHandling, CarStats::getHandling);
        displayStat(labelReliability, "%.0f%%", Car::getReliability, CarStats::getReliability);
        displayStat(labelMaxRange, "%.0f km", Car::getMaxRange, CarStats::getMaxRange);
    }

    private void displayStat(Label label, String format,
                             Function<Car, Double> carGetter,
                             Function<CarStats, Double> carStatsGetter) {
        if (item.get() == null) {
            label.setText("");
            return;
        }
        double val1, val2;
        if (item.get() instanceof Car)
            val1 = carGetter.apply((Car)item.get());
        else
            val1 = carStatsGetter.apply(((TuningPart)item.get()).improvements());
        String text = String.format(format, val1);
        if (item.get() instanceof TuningPart) {
            text = (val1 >= 0 ? "+" : "") + text;
        } else if (difference.get() != null) {
            double diffVal = carStatsGetter.apply(difference.get());
            val2 = Math.min(val1 + diffVal, carStatsGetter.apply(((Car)item.get()).getMaxCarStats()));
            String arrow = val2 < val1 ? " ▼" : val2 > val1 ? " ▲" : "";
            text += " ▶ " + String.format(format, val2) + arrow;
            if (val2 < val1) label.setTextFill(Color.RED);
            if (val2 > val1) label.setTextFill(Color.GREEN);
        }
        label.setText(text);
    }

    public ObjectProperty<Object> itemProperty() {
        return item;
    }
    public ObjectProperty<CarStats> differenceProperty() { return difference; }
}
