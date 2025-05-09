package seng201.team032.gui;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Tab;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;

import static seng201.team032.MakeCars.CARS_PATH;
import static seng201.team032.MakeParts.PARTS_PATH;

/**
 * Controller for the shop window (shop.fxml).
 *
 * @author jkr81
 */
public class ShopController extends WindowController {
    private final ArrayList<Car> cars = new ArrayList<>();
    private final ArrayList<TuningPart> tuningParts = new ArrayList<>();
    @FXML
    private Label labelMoney;
    @FXML
    private Label labelMoney1;
    @FXML
    private Label labelCarName;
    @FXML
    private Label labelPartName;
    @FXML
    private Label labelSpeed;
    @FXML
    private Label labelAddSpeed;
    @FXML
    private Label labelHandling;
    @FXML
    private Label labelAddHandling;
    @FXML
    private Label labelRange;
    @FXML
    private Label labelAddRange;
    @FXML
    private Label labelAddReliability;
    @FXML
    private Label labelCarCost;
    @FXML
    private Label labelPartCost;
    @FXML
    private Button buttonBuyCar;
    @FXML
    private Button buttonBuyPart;
    @FXML
    private Label labelDescription;
    @FXML
    private Label labelError;
    @FXML
    private ListView<Car> listViewCarsOwned;
    @FXML
    private ListView<TuningPart> listViewPartsOwned;
    @FXML
    private Tab tabParts;
    private ObservableList<Car> carsOwned;
    private ObservableList<TuningPart> partsOwned;

    /**
     * {@inheritDoc}
     */
    @Override
    public void init() {
        tabParts.setOnSelectionChanged(event -> {
            if (getPlayer().getCars().isEmpty()) {
                // Disallow player from buying tuning parts without first buying a car. Since the 'Race' button requires
                // players to have a car, allowing them to buy tuning parts without having a car could result in a
                // softlock if they run out of money
                labelError.setText("You must own a car first!");
                buttonBuyPart.setDisable(true);
            } else {
                labelError.setText("");
                buttonBuyPart.setDisable(false);
            }
        });
        Player player = getPlayer();
        labelMoney.textProperty().bind(Bindings.concat("Money: $", player.moneyProperty().asString("%,d")));
        populateCars();
        populateTuningParts();
        labelMoney1.textProperty().bind(Bindings.concat("Money: $", player.moneyProperty().asString("%,d")));
        carsOwned = FXCollections.observableArrayList(cars);
        listViewCarsOwned.setItems(carsOwned);
        listViewCarsOwned.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldCar, newCar) -> {
            setLabels(newCar);
            buttonBuyCar.setDisable(player.getCars().contains(newCar));
        }));
        listViewCarsOwned.getSelectionModel().select(0);
        partsOwned = FXCollections.observableArrayList(tuningParts);
        listViewPartsOwned.setItems(partsOwned);
        listViewPartsOwned.getSelectionModel()
                .selectedItemProperty()
                .addListener((observableValue, oldTp, newTp) -> setLabels(newTp));
        listViewPartsOwned.getSelectionModel().select(0);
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

    private void populateCars() {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = Car.readFromDisk(CARS_PATH + filename);
            cars.add(c);
        }
        cars.sort(Comparator.comparingInt(Car::getCost));
    }

    private void populateTuningParts() {
        File dir = new File(PARTS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            TuningPart tp = TuningPart.readFromDisk(PARTS_PATH + filename);
            tuningParts.add(tp);
        }
        tuningParts.sort(Comparator.comparingInt(TuningPart::getCost));
    }

    private void setLabels(Car selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        labelCarName.setText("Name: " + selected.name);
        labelSpeed.setText("Top Speed: " + selected.getSpeed() + "km/h");
        labelHandling.setText("Handling: " + selected.getHandling() + "/10");
        labelRange.setText("Max Range: " + selected.getMaxRange() + "km");
        labelCarCost.setText("Cost: " + df.format(selected.getCost()));
    }

    private void setLabels(TuningPart selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        CarStats imp = selected.improvements();
        labelPartName.setText("Name: " + selected.name());
        labelDescription.setText("Description: " + selected.description());
        labelAddSpeed.setText("Speed: " + imp.getSpeed());
        labelAddHandling.setText("Handling: " + imp.getHandling());
        labelAddReliability.setText("Reliability: " + imp.getReliability());
        labelAddRange.setText("Range: " + imp.getMaxRange());
        labelPartCost.setText("Cost: " + df.format(selected.getCost()));
    }

    @FXML
    public void purchaseCar() {
        Car selected = listViewCarsOwned.getSelectionModel().getSelectedItem();
        if (getPlayer().purchaseItem(selected)) {
            buttonBuyCar.setDisable(true);
        }
    }

    @FXML
    public void purchasePart() {
        TuningPart selected = listViewPartsOwned.getSelectionModel().getSelectedItem();
        getPlayer().purchaseItem(selected);
    }
}
