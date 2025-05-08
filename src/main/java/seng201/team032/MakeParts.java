package seng201.team032;

import seng201.team032.models.CarStats;
import seng201.team032.models.TuningPart;

public class MakeParts {
    public static final String PARTS_PATH = "src/main/resources/parts/";

    public static void main(String[] args) {
        CarStats imp1 = new CarStats(10, 0, 0, 0);
        TuningPart tp1 = new TuningPart("Sports Exhaust", 1000, "Provides a small increase in power", imp1);
        tp1.writeToDisk(PARTS_PATH + "sports-exhaust.ser");

        CarStats imp2 = new CarStats(0, .4, 0, 0);
        TuningPart tp2 = new TuningPart("Sports Brakes", 600, "Improves effectiveness of brakes by a small amount",
                imp2);
        tp2.writeToDisk(PARTS_PATH + "sports-brakes.ser");

        CarStats imp3 = new CarStats(-3, 0, 0, 20);
        TuningPart tp3 = new TuningPart("Sports Fuel Tank", 800, "Makes the fuel tank slightly bigger", imp3);
        tp3.writeToDisk(PARTS_PATH + "sports-fuel-tank.ser");

        CarStats imp4 = new CarStats(0, 0, 5, 0);
        TuningPart tp4 = new TuningPart("Sports Refit", 1200, "Refits the car with sturdier components", imp4);
        tp4.writeToDisk(PARTS_PATH + "sports-refit.ser");

        CarStats imp5 = new CarStats(20, 0, 0, -5);
        TuningPart tp5 = new TuningPart("Sports Engine", 1800, "Swaps out the engine with a more powerful one", imp5);
        tp5.writeToDisk(PARTS_PATH + "sports-engine.ser");

        CarStats imp6 = new CarStats(0, .7, 0, 0);
        TuningPart tp6 = new TuningPart("Sports Tyres", 1500, "Equips sports tyres with better handling", imp6);
        tp6.writeToDisk(PARTS_PATH + "sports-tyres.ser");

        CarStats imp7 = new CarStats(10, 0, 0, 10);
        TuningPart tp7 = new TuningPart("Weight Reduction I", 2000, "Replaces parts of the car's body with carbon " +
                "fibre components", imp7);
        tp7.writeToDisk(PARTS_PATH + "weight-reduction1.ser");

        CarStats imp8 = new CarStats(25, 0, 0, -5);
        TuningPart tp8 = new TuningPart("Racing Exhaust", 2100, "Provides a larger increase in power", imp8);
        tp8.writeToDisk(PARTS_PATH + "racing-exhaust.ser");

        CarStats imp9 = new CarStats(0, 1, 0, 0);
        TuningPart tp9 = new TuningPart("Racing Brakes", 1800, "Greatly improves brake effectiveness", imp9);
        tp9.writeToDisk(PARTS_PATH + "racing-brakes.ser");

        CarStats imp10 = new CarStats(-8, 0, 0, 50);
        TuningPart tp10 = new TuningPart("Racing Fuel Tank", 2000, "Substantially increases size of fuel tank", imp10);
        tp10.writeToDisk(PARTS_PATH + "racing-fuel-tank.ser");

        CarStats imp11 = new CarStats(0, 0, 12, 0);
        TuningPart tp11 = new TuningPart("Racing Refit", 2500, "Gives the car a complete refit", imp11);
        tp11.writeToDisk(PARTS_PATH + "racing-refit.ser");

        CarStats imp12 = new CarStats(35, 0, 0, -10);
        TuningPart tp12 = new TuningPart("Racing Engine", 3000, "Greatly increases engine power", imp12);
        tp12.writeToDisk(PARTS_PATH + "racing-engine.ser");

        CarStats imp13 = new CarStats(0, 1, 0, 0);
        TuningPart tp13 = new TuningPart("Racing Tyres", 2300, "Equips racing tyres with even better handling", imp13);
        tp13.writeToDisk(PARTS_PATH + "racing-tyres.ser");

        CarStats imp14 = new CarStats(20, 0, 0, 25);
        TuningPart tp14 = new TuningPart("Weight Reduction II", 4500, "Strips out all unnecessary components", imp14);
        tp14.writeToDisk(PARTS_PATH + "weight-reduction2.ser");

        CarStats imp15 = new CarStats(15, .5, 5, 15);
        TuningPart tp15 = new TuningPart("Sports Modification", 5000, "Provides all-round improvements for amateur " +
                "racing", imp15);
        tp15.writeToDisk(PARTS_PATH + "sports-modification.ser");
        CarStats imp16 = new CarStats(30, 1, 10, 30);
        TuningPart tp16 = new TuningPart("Racing Modification", 10000, "Provides all-round improvements for " +
                "professional racing", imp16);
        tp16.writeToDisk(PARTS_PATH + "racing-modification.ser");
    }
}
