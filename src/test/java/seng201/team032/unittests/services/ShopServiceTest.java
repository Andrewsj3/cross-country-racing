package seng201.team032.unittests.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.Player;
import seng201.team032.models.TuningPart;
import seng201.team032.services.ShopService;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for <code>ShopService</code>.
 */
public class ShopServiceTest {
    private Player player;
    private ShopService shop;
    private CarStats baseStats = new CarStats(150, 5, 80, 300);
    private CarStats maxStats = new CarStats(200, 8.5, 92, 340);

    private Car car = new Car("Nissan Leaf", 3000, baseStats, maxStats);
    private TuningPart part =
        new TuningPart("Sports Exhaust", 1000, "", new CarStats(10, 0, 0, 0));

    /**
     * Setup before test; creates player and shop service.
     */
    @BeforeEach
    public void setupTest() {
        player = new Player();
        shop = new ShopService(player);
    }

    /**
     * Tests populating the shop with cars and tuning parts.
     */
    @Test
    public void testPopulate() {
        ObservableList<Car> cars = FXCollections.observableArrayList();
        ObservableList<TuningPart> tuningParts = FXCollections.observableArrayList();
        shop.populateCars(cars);
        shop.populateTuningParts(tuningParts);
        assertFalse(cars.isEmpty());
        assertFalse(tuningParts.isEmpty());
        assertNotNull(cars.getFirst());
        assertNotNull(tuningParts.getFirst());
    }

    /**
     * Tests buying items successfully.
     */
    @Test
    public void testBuy() {
        player.setMoney(car.cost() + part.cost());

        assertTrue(shop.purchaseItem(car));
        assertTrue(shop.purchaseItem(part));

        assertEquals(0, player.getMoney());

        assertTrue(player.getCars().contains(car));
        assertTrue(player.getItems().contains(car));
        assertTrue(player.getTuningParts().contains(part));
        assertTrue(player.getItems().contains(part));
    }

    /**
     * Tests attempting to buy without enough money.
     */
    @Test
    public void testBuyNotEnoughMoney() {
        player.setMoney(1000);
        player.getCars().clear();
        player.getTuningParts().clear();
        player.getItems().clear();

        assertFalse(shop.purchaseItem(car));
        assertEquals(1000, player.getMoney());
        assertTrue(player.getCars().isEmpty());
        assertTrue(player.getItems().isEmpty());
    }

    /**
     * Tests selling.
     */
    @Test
    public void testSell() {
        player.setMoney(0);
        player.getCars().clear();
        player.getTuningParts().clear();
        player.getItems().clear();

        player.getCars().add(car);
        player.getItems().add(car);
        player.setActiveCar(car);

        shop.sellItem(car);
        assertEquals(car.getSellPrice(player.getDifficulty()), player.getMoney());
        assertNull(player.getActiveCar());
        assertTrue(player.getCars().isEmpty());
        assertTrue(player.getItems().isEmpty());

        assertThrows(IllegalArgumentException.class, () -> shop.sellItem(car));
        assertThrows(IllegalArgumentException.class, () -> shop.sellItem(part));
    }
}
