package seng201.team032.gui;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.Item;
import seng201.team032.models.TuningPart;

import java.util.function.Function;

/**
 * Controller for the part of the GUI that displays information about the
 * <code>Car</code> or <code>TuningPart</code> to which the <code>item</code>
 * property is set.
 *
 * @author jkr81
 */
public class ItemDisplayController {
    private final ObjectProperty<Item> item;
    private final ObjectProperty<Item> newItem;

    @FXML
    private Label labelName;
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

    public ItemDisplayController() {
        item = new SimpleObjectProperty<>();
        newItem = new SimpleObjectProperty<>();
        item.subscribe(this::display);
        newItem.subscribe(this::display);
    }

    public void initialize() {
        display();
    }

    /**
     * Displays the selected item's stats, whether it's a Car or TuningPart
     */
    private void display() {
        if (item.get() instanceof Car) {
            labelName.setText(((Car) item.get()).name);
        } else if (item.get() instanceof TuningPart) {
            labelName.setText(((TuningPart) item.get()).name());
            labelDescription.setText(((TuningPart) item.get()).description());
        } else {
            labelName.setText("");
            labelDescription.setText("");
        }
        displayStat(labelSpeed, "%.0f km/h", Car::getSpeed, CarStats::getSpeed);
        displayStat(labelHandling, "%.1f/10", Car::getHandling, CarStats::getHandling);
        displayStat(labelReliability, "%.0f%%", Car::getReliability, CarStats::getReliability);
        displayStat(labelMaxRange, "%.0f km", Car::getMaxRange, CarStats::getMaxRange);
    }

    /**
     * Helper function for {@link #display()}
     *
     * @param label          The label to set text for
     * @param format         How the text should be formatted
     * @param carGetter      The method of Car that gets the relevant stat
     * @param carStatsGetter The method of CarStats that gets the relevant stat
     */
    private void displayStat(Label label, String format,
                             Function<Car, Double> carGetter,
                             Function<CarStats, Double> carStatsGetter) {
        if (item.get() == null) {
            label.setText("");
            return;
        }
        double val1, val2;
        label.setTextFill(Color.BLACK);
        if (item.get() instanceof Car)
            val1 = carGetter.apply((Car) item.get());
        else
            val1 = carStatsGetter.apply(((TuningPart) item.get()).improvements());
        String text = String.format(format, val1);
        if (item.get() instanceof TuningPart) {
            text = (val1 >= 0 ? "+" : "") + text;
        } else if (newItem.get() != null) {
            val2 = carGetter.apply((Car) newItem.get());
            String arrow = val2 < val1 ? " ▼" : val2 > val1 ? " ▲" : "";
            text += " ▶ " + String.format(format, val2) + arrow;
            if (val2 < val1) label.setTextFill(Color.RED);
            if (val2 > val1) label.setTextFill(Color.GREEN);
        }
        label.setText(text);
    }

    /**
     * The <code>Car</code> or <code>TuningPart</code> to display information
     * about, or compare with a new item; may be null.
     *
     * @return the item property
     */
    public ObjectProperty<Item> itemProperty() {
        return item;
    }

    /**
     * Another <code>Car</code> or <code>TuningPart</code> whose statistics
     * will be compared with the <code>item</code> property, if not null.
     *
     * @return the new item property
     */
    public ObjectProperty<Item> newItemProperty() {
        return newItem;
    }
}
