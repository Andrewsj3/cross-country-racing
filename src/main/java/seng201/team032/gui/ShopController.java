package seng201.team032.gui;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Callback;
import seng201.team032.models.*;

import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

import static seng201.team032.MakeCars.CARS_PATH;
import static seng201.team032.MakeParts.PARTS_PATH;

/**
 * Controller for the shop window (shop.fxml).
 *
 * @author jkr81
 */
public class ShopController extends WindowController {
    private final ObservableList<Car> cars = FXCollections.observableArrayList();
    private final ObservableList<TuningPart> tuningParts = FXCollections.observableArrayList();
    @FXML
    private Label labelMoney;
    @FXML
    private Label labelMoney1;
    @FXML
    private Label labelMoney2;
    @FXML
    private ItemDisplayController itemSelectedCarController;
    @FXML
    private ItemDisplayController itemSelectedTuningPartController;
    @FXML
    private ItemDisplayController itemSelectedController;
    @FXML
    private Label labelCarCost;
    @FXML
    private Label labelPartCost;
    @FXML
    private Label labelSellPrice;
    @FXML
    private Button buttonBuyCar;
    @FXML
    private Button buttonBuyPart;
    @FXML
    private Button buttonSell;
    @FXML
    private Label labelError;
    @FXML
    private ListView<Car> listViewCars;
    @FXML
    private ListView<TuningPart> listViewParts;
    @FXML
    private ListView<Item> listViewItems;
    @FXML
    private Tab tabParts;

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
        for (Label label : Arrays.asList(labelMoney, labelMoney1, labelMoney2)) {
            label.textProperty().bind(Bindings.concat("Money: $", player.moneyProperty().asString("%,d")));
        }
        populateCars();
        populateTuningParts();
        listViewCars.setItems(cars);
        listViewCars.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldCar, newCar) -> {
            setLabelsBuyCar(newCar);
            buttonBuyCar.setDisable(player.getCars().contains(newCar));
        }));
        listViewCars.getSelectionModel().select(0);
        listViewParts.setItems(tuningParts);
        listViewParts.getSelectionModel()
                .selectedItemProperty()
                .addListener((observableValue, oldTp, newTp) -> setLabelsBuyPart(newTp));
        listViewParts.getSelectionModel().select(0);
        listViewItems.setItems(player.getItems());
        listViewItems.getSelectionModel()
                .selectedItemProperty()
                .addListener((observableValue, oldItem, newItem) -> setLabelsSell(newItem));
        if (!player.getItems().isEmpty())
            listViewItems.getSelectionModel().select(0);
        listViewItems.setCellFactory(new Callback<ListView<Item>, ListCell<Item>>() {
            @Override
            public ListCell<Item> call(ListView<Item> itemListView) {
                return new ListCell<>() {
                    protected void updateItem(Item item, boolean empty) {
                        super.updateItem(item, empty);
                        if (item == null) {
                            setText("");
                            return;
                        }
                        setText(item.toString());
                        if (item instanceof Car car) {
                            if (!car.getTuningParts().isEmpty())
                                setText(getText() + " (Upgraded)");
                        }
                    }
                };
            }
        });
        buttonSell.disableProperty().bind(listViewItems.getSelectionModel().selectedItemProperty().isNull());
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

    private void setLabelsBuyCar(Item selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        itemSelectedCarController.itemProperty().set(selected);
        labelCarCost.setText("Cost: " + df.format(selected.getCost()));
    }

    private void setLabelsBuyPart(Item selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        itemSelectedTuningPartController.itemProperty().set(selected);
        labelPartCost.setText("Cost: " + df.format(selected.getCost()));
    }

    private void setLabelsSell(Item selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        itemSelectedController.itemProperty().set(selected);
        labelSellPrice.setText("Sell price: " + (selected == null ? "N/A" : df.format(selected.getSellPrice())));
    }

    @FXML
    public void purchaseCar() {
        Car selected = listViewCars.getSelectionModel().getSelectedItem();
        if (getPlayer().purchaseItem(selected)) {
            buttonBuyCar.setDisable(true);
            listViewItems.getSelectionModel().select(0);
        }
    }

    @FXML
    public void purchasePart() {
        TuningPart selected = listViewParts.getSelectionModel().getSelectedItem();
        getPlayer().purchaseItem(selected);
    }

    @FXML
    public void sellItem() {
        Item selected = listViewItems.getSelectionModel().getSelectedItem();
        if (selected instanceof Car && !((Car) selected).getTuningParts().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING,
                    "You are about to sell an upgraded car. If you want to keep the tuning parts, you "
                    + "must first remove them from the car. Sell anyway?",
                    ButtonType.OK, ButtonType.CANCEL);
            if (alert.showAndWait().filter(response -> response == ButtonType.CANCEL).isPresent())
                return;
        }
        getPlayer().sellItem(selected);
        Car car = listViewCars.getSelectionModel().getSelectedItem();
        if (car == selected)
            buttonBuyCar.setDisable(false);
    }
}
