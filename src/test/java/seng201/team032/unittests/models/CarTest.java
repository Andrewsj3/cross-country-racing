package seng201.team032.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.models.TuningPart;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CarTest {
    private CarStats baseStats = new CarStats(150, 5, 80, 300);
    private CarStats maxStats = new CarStats(200, 8.5, 92, 340);
    private Car car = new Car("Nissan Leaf", 3000, baseStats, maxStats);
    private TuningPart tp;
    private CarStats tpStats;

    @BeforeEach
    void setup() {
        car = new Car("Nissan Leaf", 3000, baseStats, maxStats);
    }

    @Test
    void addAndSubtractPastLimit() {
        tpStats = new CarStats(60, 0, 0, 0);
        tp = new TuningPart("Engine upgrade", 100, "Increases top speed", tpStats);
        car.addTuningPart(tp);
        assertEquals(maxStats.getSpeed(), car.getSpeed());
        car.removeTuningPart(tp);
        assertEquals(baseStats.getSpeed(), car.getSpeed());
    }

    @Test
    void addAndSubtractToLimit() {
        tpStats = new CarStats(40, 0, 0, 0);
        tp = new TuningPart("Engine upgrade", 100, "Increases top speed", tpStats);
        car.addTuningPart(tp);
        assertEquals(190, car.getSpeed());
        car.removeTuningPart(tp);
        assertEquals(baseStats.getSpeed(), car.getSpeed());
    }

    @Test
    void testReliabilityLimit() {
        maxStats = new CarStats(200, 8.5, 105, 340);
        car = new Car("Nissan Leaf", 3000, baseStats, maxStats);
        tpStats = new CarStats(0, 0, 22, 0);
        tp = new TuningPart("Engine refit", 100, "Increases reliability", tpStats);
        car.addTuningPart(tp);
        assertEquals(CarStats.RELIABILITY_MAX, car.getReliability());
    }

    @Test
    void testHandlingLimit() {
        maxStats = new CarStats(200, 12, 92, 340);
        car = new Car("Nissan Leaf", 3000, baseStats, maxStats);
        tpStats = new CarStats(0, 6, 0, 0);
        tp = new TuningPart("Racing suspension", 100, "Increases handling", tpStats);
        car.addTuningPart(tp);
        assertEquals(CarStats.HANDLING_MAX, car.getHandling());
    }

    @Test
    void testApplyTuningPartTwice() {
        tpStats = new CarStats(10, 0, 0, 0);
        tp = new TuningPart("Sports exhaust", 100, "Small power increase", tpStats);
        car.addTuningPart(tp);
        Throwable t = assertThrows(IllegalArgumentException.class, () -> car.addTuningPart(tp));
        assertEquals(Car.DUPLICATE_TUNING_PART_MSG, t.getMessage());
    }

    @Test
    void testRemoveTuningPartTwice() {
        tpStats = new CarStats(10, 0, 0, 0);
        tp = new TuningPart("Sports exhaust", 100, "Small power increase", tpStats);
        car.addTuningPart(tp);
        car.removeTuningPart(tp);
        assert car.getTuningParts().isEmpty();
        Throwable t = assertThrows(NoSuchElementException.class, () -> car.removeTuningPart(tp));
        assertEquals(Car.MISSING_TUNING_PART_MSG, t.getMessage());
    }

    @Test
    void testBreakCarImmutability() {
        baseStats = new CarStats(150, 5, 80, 300, true);
        maxStats = new CarStats(200, 8.5, 92, 340, true);
        Throwable t = assertThrows(IllegalStateException.class,
                () -> car = new Car("Nissan Leaf", 3000, baseStats, maxStats));
        assertEquals(Car.IMMUTABLE_CAR_STATS_MSG, t.getMessage());
    }

    @Test
    void testBreakCarStatsImmutability() {
        CarStats immutableStats = new CarStats(10, 10, 10, 10);
        Throwable t = assertThrows(IllegalStateException.class, () -> immutableStats.addSpeed(5));
        assertEquals(CarStats.MODIFY_IMMUTABLE_MSG, t.getMessage());
    }

    @Test
    void testBreakTuningPartImmutability() {
        tpStats = new CarStats(10, 0, 0, 0, true);
        Throwable t = assertThrows(IllegalStateException.class, () -> new TuningPart("test", 100, "test", tpStats));
        assertEquals(TuningPart.TUNING_PART_IMMUTABLE_MSG, t.getMessage());
    }
}
