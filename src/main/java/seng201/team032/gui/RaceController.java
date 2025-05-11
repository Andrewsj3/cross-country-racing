package seng201.team032.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import seng201.team032.models.Car;
import seng201.team032.models.Race;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

import static seng201.team032.MakeCars.CARS_PATH;

/**
 * Controller responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceController extends WindowController {
    private final ArrayList<Car> opponents = new ArrayList<>();
    private final ArrayList<Car> opponentChoices = new ArrayList<>();
    Random rand = new Random();
    ScheduledFuture<?> handle;
    ScheduledExecutorService scheduler;
    @FXML
    private Button buttonStop;
    private Race selectedRace;

    public void init(Race race) {
        getGameApplication().getStage().setOnCloseRequest(windowEvent -> stopRace());
        buttonStop.setOnAction(actionEvent -> stopRace());
        selectedRace = race;
        scheduler = Executors.newScheduledThreadPool(1);
        Runnable task = this::mainLoop;
        System.out.println("Race name: " + race.getName());
        System.out.println("Selected route: " + race.getSelectedRoute().getName());
        System.out.println("# Opponents: " + race.getEntries());
        System.out.println("Prize money: " + race.getPrizeMoney());
        populateOpponents();
        selectOpponents();
        getPlayer().getActiveCar().resetDistanceTravelled();
        handle = scheduler.scheduleAtFixedRate(task, 3, 1, TimeUnit.SECONDS);
        countdown();
    }

    private void populateOpponents() {
        File dir = new File(CARS_PATH);
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Car c = Car.readFromDisk(CARS_PATH + filename);
            opponentChoices.add(c);
        }
        opponentChoices.sort(Comparator.comparingInt(Car::getCost));
    }

    private void selectOpponents() {
        opponents.clear();
        int lowerBound, upperBound;
        upperBound = switch (selectedRace.getEntries()) {
            case 5 -> {
                lowerBound = 0;
                yield 1;
            }
            case 7 -> {
                lowerBound = 0;
                yield 2;
            }
            case 9 -> {
                lowerBound = 2;
                yield 3;
            }
            case 11 -> {
                lowerBound = 2;
                yield 4;
            }
            default -> {
                lowerBound = 4;
                yield 5;
            }
        };
        for (int i = 0; i < selectedRace.getEntries(); ++i) {
            try {
                Car opponent = (Car) opponentChoices.get(getGameApplication().randInt(lowerBound, upperBound)).clone();
                opponents.add(opponent);
            } catch (CloneNotSupportedException e) {
                throw new RuntimeException(e);
            }
        }

    }

    private void mainLoop() {
        Car playerCar = getPlayer().getActiveCar();
        for (Car c : opponents) {
            System.out.printf("%s: %.0fm\n", c.name, c.getTotalDistanceTravelled());
            c.move(selectedRace.getSelectedRoute(), getGameApplication()::randDouble);
        }
        System.out.printf("%s (You): %.0fm\n", playerCar.name, playerCar.getTotalDistanceTravelled());
        playerCar.move(selectedRace.getSelectedRoute());
    }

    private void countdown() {
        try {
            System.out.println("3...");
            Thread.sleep(1000);
            System.out.println("2...");
            Thread.sleep(1000);
            System.out.println("1...");
            Thread.sleep(1000);
            System.out.println("Go!");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void stopRace() {
        handle.cancel(true);
        scheduler.close();
        getGameApplication().goToMain();
    }
}
