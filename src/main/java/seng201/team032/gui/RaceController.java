package seng201.team032.gui;

import seng201.team032.models.Car;
import seng201.team032.models.Race;

import java.util.ArrayList;

/**
 * Controller responsible for simulating the chosen race. 1 second in real life = 1 minute in-game.
 */
public class RaceController extends WindowController {
    private Race selectedRace;
    private ArrayList<Car> opponents;

    public void init(Race race) {
        selectedRace = race;
        System.out.println("Race name: " + race.getName());
        System.out.println("Selected route: " + race.getSelectedRoute().getName());
        System.out.println("# Opponents: " + race.getEntries());
        System.out.println("Prize money: " + race.getPrizeMoney());
    }
}
