package seng201.team032.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team032.models.*;
import seng201.team032.services.RaceService;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class RaceServiceTest {
    private Player player;
    private Car car;
    private RaceService raceService;
    private boolean flag;

    /**
     * Setup before test; creates player and race service.
     */
    @BeforeEach
    public void setupTest() {
        player = new Player();

        CarStats baseStats = new CarStats(150, 5, 80, 300);
        CarStats maxStats = new CarStats(200, 8.5, 92, 340);
        car = new Car("Nissan Leaf", 3000, baseStats, maxStats);
        player.getItems().add(car);
        player.getCars().add(car);
        player.setActiveCar(car);

        Race race = new Race("Beginners' race", 2, 5, 1000);
        Route route = new Route("Road", "", null, 250, 1, 0);
        route.setFuelStopDistance(50);
        route.setEncounterTravellers(false);
        race.addRoute(route);

        race.setSelectedRoute(route);

        raceService = new RaceService(race, player);

        raceService.setOnEvent((m, cb) -> {});
        raceService.setOnUpdate(() -> {});
        raceService.setOnFinished(() -> {});
    }

    @Test
    public void testOpponentsExist() {
        assertTrue(raceService.getSortedCars().size() > 1);
    }

    @Test
    public void testEventHappens() {
        flag = false;
        raceService.setOnEvent((m, cb) -> {
            flag = true;
        });
        int minutes = (int) Math.ceil(250000.0 / car.getDistancePerMinute());
        for (int i = 0; i < minutes; i++)
            if (!flag)
                raceService.mainLoop();
        assertTrue(flag);
    }

    @Test
    public void testRefuel() {
        raceService.toggleShouldPit();
        car.resetDistanceTravelled();
        car.travel(50 * 1000 - car.getDistancePerMinute() / 2);
        car.setRangeRemaining(100000);
        raceService.mainLoop(); /* travels up to 2500 metres */
        assertTrue(car.getRangeRemaining() >= 300000 - car.getDistancePerMinute());
    }

    @Test
    public void testDontRefuel() {
        car.resetDistanceTravelled();
        car.travel(50 * 1000 - car.getDistancePerMinute() / 2);
        car.setRangeRemaining(100000);
        raceService.mainLoop(); /* travels up to 2500 metres */
        assertTrue(car.getRangeRemaining() < 100000);
    }

    @Test
    public void testBreakdown() {
        int startingMoney = player.getMoney();
        /* Make reliability 0% */
        car.addTuningPart(new TuningPart("Defective engine", 0, "",
                new CarStats(0, 0, -80, 0)));
        flag = false;
        raceService.setOnEvent((m, cb) -> {
            if (!flag && m.contains("broke down")) {
                flag = true;
                cb.accept(true);
                assertTrue(player.getMoney() < startingMoney);
            }
        });
        for (int i = 0; i < 90; i++)
            if (!flag)
                raceService.mainLoop();
        assertTrue(flag);
    }

    @Test
    public void testBreakdownInsufficientMoney() {
        player.setMoney(0);
        /* Make reliability 0% */
        car.addTuningPart(new TuningPart("Defective engine", 0, "",
                new CarStats(0, 0, -80, 0)));
        flag = false;
        raceService.setOnEvent((m, cb) -> {
            if (!flag && m.contains("broke down")) {
                flag = true;
                assertNull(cb);
            }
        });
        for (int i = 0; i < 90; i++)
            if (!flag)
                raceService.mainLoop();
        assertTrue(flag);
    }
}
