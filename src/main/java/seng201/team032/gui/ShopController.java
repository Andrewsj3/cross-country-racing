package seng201.team032.gui;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Callback;
import seng201.team032.models.Car;
import seng201.team032.models.Item;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;
import seng201.team032.services.ShopService;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.function.Predicate;

/**
 * Controller for the shop window (shop.fxml).
 *
 * @author jkr81
 */
public class ShopController extends WindowController {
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
    private Label labelPartQty;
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
    private ShopService shop;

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
        shop = new ShopService(player);
        for (Label label : Arrays.asList(labelMoney, labelMoney1, labelMoney2)) {
            label.textProperty().bind(Bindings.concat("Money: $", player.moneyProperty().asString("%,d")));
        }
        ObservableList<Car> cars = FXCollections.observableArrayList();
        ObservableList<TuningPart> tuningParts = FXCollections.observableArrayList();
        shop.populateCars(cars);
        shop.populateTuningParts(tuningParts);
        listViewCars.setItems(cars);
        listViewCars.getSelectionModel().selectedItemProperty().addListener(((observableValue, oldCar, newCar) -> {
            setLabelsBuyCar(newCar);
            buttonBuyCar.setDisable(player.ownsCar(newCar));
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
        if (!player.getItems().isEmpty()) listViewItems.getSelectionModel().select(0);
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
                            if (!car.getTuningParts().isEmpty()) setText(getText() + " (Upgraded)");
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

    private void setLabelsBuyCar(Item selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        itemSelectedCarController.itemProperty().set(selected);
        labelCarCost.setText("Cost: " + df.format(selected.cost()));
    }

    private void setLabelsBuyPart(Item selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        itemSelectedTuningPartController.itemProperty().set(selected);
        labelPartCost.setText("Cost: " + df.format(selected.cost()));
        Predicate<Item> same = item -> (item instanceof TuningPart && ((TuningPart) item).name()
                .equals(((TuningPart) selected).name()));
        labelPartQty.textProperty()
                .bind(Bindings.concat("Inventory: ", Bindings.size(getPlayer().getItems().filtered(same))));
    }

    private void setLabelsSell(Item selected) {
        DecimalFormat df = new DecimalFormat("$##,###");
        itemSelectedController.itemProperty().set(selected);
        labelSellPrice.setText("Sell price: " + (selected == null ? "N/A" : df.format(
                selected.getSellPrice(getPlayer().getDifficulty()))));
    }

    /**
     * Attempts to purchase a car from the shop. If successful, the car cannot be bought again unless it is sold
     */
    @FXML
    public void purchaseCar() {
        Car selected = listViewCars.getSelectionModel().getSelectedItem();
        if (shop.purchaseItem(selected)) {
            buttonBuyCar.setDisable(true);
            listViewItems.getSelectionModel().select(0);
        }
    }

    /**
     * Attempts to purchase a tuning part from the shop. Will do nothing if the player doesn't have enough money
     */
    @FXML
    public void purchasePart() {
        TuningPart selected = listViewParts.getSelectionModel().getSelectedItem();
        shop.purchaseItem(selected);
    }

    /**
     * Sells the selected item. If the item is a car, check to see if it has tuning parts and warn if so.
     */
    @FXML
    public void sellItem() {
        Item selected = listViewItems.getSelectionModel().getSelectedItem();
        if (selected instanceof Car && !((Car) selected).getTuningParts().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING,
                    "You are about to sell an upgraded car. If you want to keep the tuning parts, you " + "must first" +
                            " remove them from the car. Sell anyway?",
                    ButtonType.OK, ButtonType.CANCEL);
            if (alert.showAndWait().filter(response -> response == ButtonType.CANCEL).isPresent()) return;
        }
        shop.sellItem(selected);
        Car car = listViewCars.getSelectionModel().getSelectedItem();
        if (car == selected) buttonBuyCar.setDisable(false);
    }
}
