package seng201.team032;

import seng201.team032.models.Route;

/**
 * Utility class to make routes for races. All routes are stored in `src/main/resources/routes/` with an extension
 * .ser for Serialized. Note some routes will be reused for different races. Routes with 'short' in the filename are
 * for races 1 and 2, 'medium' for 3 and 4, and 'long' for 5 and 6.
 */
public class MakeRoutes {
    public static final String ROUTES_PATH = "src/main/resources/routes/";

    public static void main(String[] args) {
        // For races 1 and 2
        Route route1 = new Route("Valley", "A long straight road through a valley", null, 280, 1, 0.2);
        route1.setFuelStopDistance(100);
        route1.writeToDisk(ROUTES_PATH + "valley-short.ser");

        Route route2 = new Route("Desert", "A lonely desert highway", null, 230, 1, 0.25);
        route2.setFuelStopDistance(100);
        route2.writeToDisk(ROUTES_PATH + "desert-short.ser");

        Route route3 = new Route("Countryside", "A bumpy track through the countryside", "animal crossings", 250, 1,
                0.3);
        route3.setFuelStopDistance(120);
        route3.writeToDisk(ROUTES_PATH + "countryside-short.ser");

        // For races 3 and 4
        Route route4 = new Route("Mountains", "A winding slippy road through the mountains", "a blizzard", 320, 2, 0.4);
        route4.setFuelStopDistance(150);
        route4.writeToDisk(ROUTES_PATH + "mountains-medium.ser");

        Route route5 = new Route("Hills", "A hilly road with many ups and downs", null, 350, 2, 0.3);
        route5.setFuelStopDistance(110);
        route5.writeToDisk(ROUTES_PATH + "hills-medium.ser");

        Route route6 = new Route("Dirt", "A very uneven road with many bumps and obstacles", "sandstorms", 300, 2, 0.4);
        route6.setFuelStopDistance(130);
        route6.writeToDisk(ROUTES_PATH + "dirt-medium.ser");

        Route route7 = new Route("Streets", "A well-paved road but with many sharp corners", "a road accident", 310, 2,
                0.6);
        route7.setFuelStopDistance(70);
        route7.writeToDisk(ROUTES_PATH + "streets-medium.ser");

        // For races 5 and 6
        Route route8 = new Route("Death Valley", "A long sandy road in an extremely arid desert", "extreme heat", 440,
                3, 0.5);
        route8.setFuelStopDistance(200);
        route8.writeToDisk(ROUTES_PATH + "desert-long.ser");

        Route route9 = new Route("Volcano", "A narrow road along the rim of an active volcano", "an eruption", 460, 3,
                0.7);
        route9.setFuelStopDistance(210);
        route9.writeToDisk(ROUTES_PATH + "volcano-long.ser");

        Route route10 = new Route("Tundra", "A winding path frozen solid by the extreme cold", "black ice", 460, 3,
                0.6);
        route10.setFuelStopDistance(210);
        route10.writeToDisk(ROUTES_PATH + "tundra-long.ser");

        Route route11 = new Route("Rocky Mountains", "A steep path with sheer drops", "rockfall", 440, 3, 0.75);
        route11.setFuelStopDistance(190);
        route11.writeToDisk(ROUTES_PATH + "mountains-long.ser");

        Route route12 = new Route("Superhighway", "An extremely long and straight road", null, 520, 3, 0.1);
        route12.setFuelStopDistance(160);
        route12.writeToDisk(ROUTES_PATH + "highway-long.ser");

        Route route13 = new Route("Forest", "A gruelling, technical track that tests even the best drivers",
                "fallen " + "trees", 500, 3, 0.9);
        route13.setFuelStopDistance(250);
        route13.writeToDisk(ROUTES_PATH + "forest-long.ser");
    }

}
