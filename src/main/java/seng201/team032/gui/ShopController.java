package seng201.team032.gui;

import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team032.models.Car;
import seng201.team032.models.Player;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static seng201.team032.MakeCars.CARS_PATH;

/**
 * Controller for the shop window (shop.fxml).
 *
 * @author jkr81
 */
public class ShopController extends WindowController {
    private static final int NUM_CARS = 6;
    private final ArrayList<Car> cars = new ArrayList<>();
    private List<Button> buttons;
    @FXML
    private Label labelMoney;
    @FXML
    private Label labelName1;
    @FXML
    private Label labelName2;
    @FXML
    private Label labelName3;
    @FXML
    private Label labelName4;
    @FXML
    private Label labelName5;
    @FXML
    private Label labelName6;
    @FXML
    private Label labelSpeed1;
    @FXML
    private Label labelSpeed2;
    @FXML
    private Label labelSpeed3;
    @FXML
    private Label labelSpeed4;
    @FXML
    private Label labelSpeed5;
    @FXML
    private Label labelSpeed6;
    @FXML
    private Label labelHandling1;
    @FXML
    private Label labelHandling2;
    @FXML
    private Label labelHandling3;
    @FXML
    private Label labelHandling4;
    @FXML
    private Label labelHandling5;
    @FXML
    private Label labelHandling6;
    @FXML
    private Label labelRange1;
    @FXML
    private Label labelRange2;
    @FXML
    private Label labelRange3;
    @FXML
    private Label labelRange4;
    @FXML
    private Label labelRange5;
    @FXML
    private Label labelRange6;
    @FXML
    private Label labelCost1;
    @FXML
    private Label labelCost2;
    @FXML
    private Label labelCost3;
    @FXML
    private Label labelCost4;
    @FXML
    private Label labelCost5;
    @FXML
    private Label labelCost6;
    @FXML
    private Button buttonBuy1;
    @FXML
    private Button buttonBuy2;
    @FXML
    private Button buttonBuy3;
    @FXML
    private Button buttonBuy4;
    @FXML
    private Button buttonBuy5;
    @FXML
    private Button buttonBuy6;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        Player player = getPlayer();
        labelMoney.textProperty().bind(Bindings.concat("Money: $", player.moneyProperty().asString("%,d")));
        List<Label> names = List.of(labelName1, labelName2, labelName3, labelName4, labelName5, labelName6);
        List<Label> speeds = List.of(labelSpeed1, labelSpeed2, labelSpeed3, labelSpeed4, labelSpeed5, labelSpeed6);
        List<Label> handling = List.of(labelHandling1, labelHandling2, labelHandling3, labelHandling4, labelHandling5,
                labelHandling6);
        List<Label> ranges = List.of(labelRange1, labelRange2, labelRange3, labelRange4, labelRange5, labelRange6);
        List<Label> costs = List.of(labelCost1, labelCost2, labelCost3, labelCost4, labelCost5, labelCost6);
        buttons = List.of(buttonBuy1, buttonBuy2, buttonBuy3, buttonBuy4, buttonBuy5, buttonBuy6);
        populateRaces();
        DecimalFormat df = new DecimalFormat("$##,###");
        for (int i = 0; i < NUM_CARS; ++i) {
            Car c = cars.get(i);
            boolean carBought = player.getCars().contains(c);
            names.get(i).setText("Name: " + c.name + (carBought ? " (bought)" : ""));
            speeds.get(i).setText("Top Speed: " + c.getSpeed() + "km/h");
            handling.get(i).setText("Handling: " + c.getHandling() + "/10");
            ranges.get(i).setText("Max Range: " + c.getMaxRange() + "km");
            costs.get(i).setText("Cost: " + df.format(c.getCost()));
            int finalI = i;
            buttons.get(i).setOnAction((e) -> {
                onBuyClicked(finalI);
                names.get(finalI).setText("Name: " + c.name + (carBought ? " (bought)" : ""));
            });
            if (carBought) {
                buttons.get(i).setDisable(true);
            }
        }
    }

    /**
     * Goes from the shop to the garage.
     */
    @FXML
    public void goToGarage() {
        this.getGameApplication().goToGarage();
    }

    /**
     * Goes from the shop to the main screen.
     */
    @FXML
    public void goToMain() {
        this.getGameApplication().goToMain();
    }

    private void populateRaces() {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = Car.readFromDisk(CARS_PATH + filename);
            cars.add(c);
        }
        cars.sort(Comparator.comparingInt(Car::getCost));
    }

    private void onBuyClicked(int i) {
        if (getPlayer().purchaseCar(cars.get(i))) {
            buttons.get(i).setDisable(true);
        }
    }
}
