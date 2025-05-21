package seng201.team032;

import seng201.team032.models.Race;
import seng201.team032.models.Route;
import seng201.team032.services.DiskService;

import java.util.ArrayList;
import java.util.Comparator;

import static seng201.team032.MakeRoutes.ROUTES_DIR_PATH;

/**
 * Utility class to create races which are stored in src/main/resources/races.ser
 */
public class MakeRaces {
    private static final String RACES_PATH = "../src/main/resources/races.ser";
    private static ArrayList<Route> shortRoutes;
    private static ArrayList<Route> mediumRoutes;
    private static ArrayList<Route> longRoutes;

    public static void main(String[] args) {
        ArrayList<Race> races = new ArrayList<>();

        populateRouteCategories();
        Race race1 = new Race("Sunday Cup", 2, 5, 3000);
        race1.addRoute(shortRoutes.getFirst());
        race1.addRoute(shortRoutes.getLast());
        races.add(race1);

        Race race2 = new Race("Clubman Cup", 2, 7, 4000);
        race2.addRoute(shortRoutes.getFirst());
        race2.addRoute(shortRoutes.get(1));
        races.add(race2);

        Race race3 = new Race("Tuning Car Cup", 2, 9, 6000);
        race3.addRoute(mediumRoutes.get(1));
        race3.addRoute(mediumRoutes.get(2));
        race3.addRoute(mediumRoutes.getLast());
        races.add(race3);

        Race race4 = new Race("Sports Car Grand Prix", 2, 11, 7000);
        race4.addRoute(mediumRoutes.getFirst());
        race4.addRoute(mediumRoutes.get(1));
        race4.addRoute(mediumRoutes.getLast());
        races.add(race4);

        Race race5 = new Race("National Championship", 2, 13, 10000);
        race5.addRoute(longRoutes.getFirst());
        race5.addRoute(longRoutes.get(2));
        race5.addRoute(longRoutes.get(3));
        race5.addRoute(longRoutes.get(4));
        races.add(race5);

        Race race6 = new Race("World Championship", 2, 15, 15000);
        race6.addRoute(longRoutes.getFirst());
        race6.addRoute(longRoutes.get(1));
        race6.addRoute(longRoutes.get(2));
        race6.addRoute(longRoutes.getLast());
        races.add(race6);

        DiskService.writeToDisk(RACES_PATH, races);
    }

    static void populateRouteCategories() {
        shortRoutes = DiskService.readFromDisk(ROUTES_DIR_PATH + "short.ser");
        mediumRoutes = DiskService.readFromDisk(ROUTES_DIR_PATH + "medium.ser");
        longRoutes = DiskService.readFromDisk(ROUTES_DIR_PATH + "long.ser");
        shortRoutes.sort(Comparator.comparing(Route::getName));
        mediumRoutes.sort(Comparator.comparing(Route::getName));
        longRoutes.sort(Comparator.comparing(Route::getName));
    }
}
