package seng201.team032;

import seng201.team032.models.Route;
import seng201.team032.services.DiskService;

import java.util.ArrayList;

/**
 * Utility class to make routes for races. All routes are stored in `src/main/resources/routes/` with an extension
 * .ser for Serialized. Note some routes will be reused for different races. Routes in 'short' are
 * for races 1 and 2, 'medium' for 3 and 4, and 'long' for 5 and 6.
 */
public class MakeRoutes {
    public static final String ROUTES_DIR_PATH = "../src/main/resources/routes/";

    public static void main(String[] args) {
        ArrayList<Route> shortRoutes = new ArrayList<>();
        ArrayList<Route> mediumRoutes = new ArrayList<>();
        ArrayList<Route> longRoutes = new ArrayList<>();

        // For races 1 and 2
        Route route1 = new Route("Valley", "A long straight road through a valley", null, 280, 1, 0.2);
        route1.setFuelStopDistance(100);
        shortRoutes.add(route1);

        Route route2 = new Route("Desert", "A lonely desert highway", null, 230, 1, 0.25);
        route2.setFuelStopDistance(100);
        shortRoutes.add(route2);

        Route route3 = new Route("Countryside", "A bumpy track through the countryside", "animal crossings", 250, 1,
                0.3);
        route3.setFuelStopDistance(120);
        shortRoutes.add(route3);

        // For races 3 and 4
        Route route4 = new Route("Mountains", "A winding slippy road through the mountains", "a blizzard", 320, 2, 0.4);
        route4.setFuelStopDistance(150);
        mediumRoutes.add(route4);

        Route route5 = new Route("Hills", "A hilly road with many ups and downs", null, 350, 2, 0.3);
        route5.setFuelStopDistance(110);
        mediumRoutes.add(route5);

        Route route6 = new Route("Dirt", "A very uneven road with many bumps and obstacles", "sandstorms", 300, 2, 0.4);
        route6.setFuelStopDistance(130);
        mediumRoutes.add(route6);

        Route route7 = new Route("Streets", "A well-paved road but with many sharp corners", "a road accident", 310, 2,
                0.6);
        route7.setFuelStopDistance(70);
        mediumRoutes.add(route7);

        // For races 5 and 6
        Route route8 = new Route("Death Valley", "A long sandy road in an extremely arid desert", "extreme heat", 440,
                3, 0.5);
        route8.setFuelStopDistance(200);
        longRoutes.add(route8);

        Route route9 = new Route("Volcano", "A narrow road along the rim of an active volcano", "an eruption", 460, 3,
                0.7);
        route9.setFuelStopDistance(210);
        longRoutes.add(route9);

        Route route10 = new Route("Tundra", "A winding path frozen solid by the extreme cold", "black ice", 460, 3,
                0.6);
        route10.setFuelStopDistance(210);
        longRoutes.add(route10);

        Route route11 = new Route("Rocky Mountains", "A steep path with sheer drops", "rockfall", 440, 3, 0.75);
        route11.setFuelStopDistance(190);
        longRoutes.add(route11);

        Route route12 = new Route("Superhighway", "An extremely long and straight road", null, 520, 3, 0.1);
        route12.setFuelStopDistance(160);
        longRoutes.add(route12);

        Route route13 = new Route("Forest", "A gruelling, technical track that tests even the best drivers",
                "fallen " + "trees", 500, 3, 0.9);
        route13.setFuelStopDistance(250);
        longRoutes.add(route13);

        DiskService.writeToDisk(ROUTES_DIR_PATH + "short.ser", shortRoutes);
        DiskService.writeToDisk(ROUTES_DIR_PATH + "medium.ser", mediumRoutes);
        DiskService.writeToDisk(ROUTES_DIR_PATH + "long.ser", longRoutes);
    }
}
