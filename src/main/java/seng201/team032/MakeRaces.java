package seng201.team032;

import seng201.team032.models.Race;
import seng201.team032.models.Route;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;

import static seng201.team032.MakeRoutes.ROUTES_PATH;

/**
 * Utility class to create races which are stored in src/main/resources/races
 */
public class MakeRaces {
    private static final String RACES_PATH = "src/main/resources/races/";
    private static final File dir = new File(ROUTES_PATH);
    private static final ArrayList<Route> shortRoutes = new ArrayList<>();
    private static final ArrayList<Route> mediumRoutes = new ArrayList<>();
    private static final ArrayList<Route> longRoutes = new ArrayList<>();

    public static void main(String[] args) {
        populateRouteCategories();
        System.out.println(shortRoutes);
        System.out.println(mediumRoutes);
        System.out.println(longRoutes);
        Race race1 = new Race("Sunday Cup", 1, 5, 3000);
        race1.addRoute(shortRoutes.getFirst());
        race1.addRoute(shortRoutes.getLast());
        race1.writeToDisk(RACES_PATH + "race1.ser");

        Race race2 = new Race("Clubman Cup", 1.5, 7, 4000);
        race2.addRoute(shortRoutes.getFirst());
        race2.addRoute(shortRoutes.get(1));
        race2.writeToDisk(RACES_PATH + "race2.ser");

        Race race3 = new Race("Tuning Car Cup", 2, 9, 6000);
        race3.addRoute(mediumRoutes.get(1));
        race3.addRoute(mediumRoutes.get(2));
        race3.addRoute(mediumRoutes.getLast());
        race3.writeToDisk(RACES_PATH + "race3.ser");

        Race race4 = new Race("Sports Car Grand Prix", 2.5, 11, 7000);
        race4.addRoute(mediumRoutes.getFirst());
        race4.addRoute(mediumRoutes.get(1));
        race4.addRoute(mediumRoutes.getLast());
        race4.writeToDisk(RACES_PATH + "race4.ser");

        Race race5 = new Race("National Championship", 3, 13, 10000);
        race5.addRoute(longRoutes.getFirst());
        race5.addRoute(longRoutes.get(2));
        race5.addRoute(longRoutes.get(3));
        race5.addRoute(longRoutes.get(4));
        race5.writeToDisk(RACES_PATH + "race5.ser");

        Race race6 = new Race("World Championship", 4, 15, 15000);
        race6.addRoute(longRoutes.getFirst());
        race6.addRoute(longRoutes.get(1));
        race6.addRoute(longRoutes.get(2));
        race6.addRoute(longRoutes.getLast());
        race6.writeToDisk(RACES_PATH + "race6.ser");
    }

    static void populateRouteCategories() {
        for (File child : dir.listFiles()) {
            String filename = child.getName();
            Route r = Route.readFromDisk(ROUTES_PATH + filename);
            if (filename.contains("short")) {
                shortRoutes.add(r);
            } else if (filename.contains("medium")) {
                mediumRoutes.add(r);
            } else if (filename.contains("long")) {
                longRoutes.add(r);
            }
        }
        shortRoutes.sort(Comparator.comparing(Route::getName));
        mediumRoutes.sort(Comparator.comparing(Route::getName));
        longRoutes.sort(Comparator.comparing(Route::getName));
    }
}
