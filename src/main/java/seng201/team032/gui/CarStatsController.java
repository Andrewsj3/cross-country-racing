package seng201.team032.gui;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.TuningPart;

import java.util.function.Function;

/*
 * The property "item" is a hack for now; Object should not be used -- can clean
 * up by having some interface or superclass of Car and TuningPart, or having this
 * only use CarStats, or not use CarStats when given a Car (use Car::getSpeed
 * etc.) and this gets renamed ItemController or ItemDisplayController etc.
 *
 * The other related hacky part is setting name/description -- anyway either we get
 * rid of those labels and they just go in the containing window, or if we decide
 * that we want the name etc. shown in this place in e.g. the upgrade window then
 * they stay in here.
 *
 * Other than that good enough to demonstrate
 */
public class CarStatsController {
    private ObjectProperty<CarStats> carStats1;
    private ObjectProperty<CarStats> carStats2;
    private ObjectProperty<Object> item; // see comment above
    private boolean forTuningPart;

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
        carStats1 = new SimpleObjectProperty<>();
        carStats2 = new SimpleObjectProperty<>();
        item = new SimpleObjectProperty<>();
        carStats1.subscribe(this::display);
        carStats2.subscribe(this::display);
        item.subscribe(obj -> {
            /*
             * hacky, for demonstration
             */
            if (obj == null) {carStats1.set(null); return;}
            forTuningPart = obj instanceof TuningPart;
            if (!forTuningPart) {
                labelName.setText(((Car)obj).name);
                labelDescription.setText("");
                carStats1.set(((Car) obj).getBaseStats());
            } else {
                labelName.setText(((TuningPart)obj).name());
                labelDescription.setText(((TuningPart)obj).description());
                carStats1.set(((TuningPart) obj).improvements());
            }
        });
    }

    public void initialize() {
        display();
    }

    private void display() {
        if (item.get() == null && carStats1.get() != null) labelName.setText("My vehicle");
        displayStat(labelSpeed, "%.0f km/h", CarStats::getSpeed);
        displayStat(labelHandling, "%.0f/10", CarStats::getHandling);
        displayStat(labelReliability, "%.0f%%", CarStats::getReliability);
        displayStat(labelMaxRange, "%.0f km", CarStats::getMaxRange);
    }

    private void displayStat(Label label, String format, Function<CarStats, Double> getter) {
        if (carStats1.get() == null) {
            label.setText("");
            return;
        }
        if (carStats2.get() == null) {
            double val = getter.apply(carStats1.get());
            String prefix = forTuningPart && val >= 0 ? "+" : "";
            label.setText(prefix + String.format(format, val));
        } else {
            double val1 = getter.apply(carStats1.get());
            double val2 = getter.apply(carStats2.get());
            String arrow = val2 < val1 ? " ▼" : val2 > val1 ? " ▲" : "";
            label.setText(String.format(format, val1) + " ▶ " + String.format(format, val2) + arrow);
            if (val2 < val1) label.setTextFill(Color.RED);
            if (val2 > val1) label.setTextFill(Color.GREEN);
        }
    }

    public ObjectProperty<CarStats> carStats1Property() {
        return carStats1;
    }

    public ObjectProperty<CarStats> carStats2Property() {
        return carStats2;
    }

    public ObjectProperty<Object> itemProperty() {
        return item;
    }
}
