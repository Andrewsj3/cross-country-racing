package seng201.team032;

import seng201.team032.models.CarStats;
import seng201.team032.models.TuningPart;
import seng201.team032.services.DiskService;

import java.util.ArrayList;

public class MakeParts {
    private static final String PARTS_PATH = "../src/main/resources/parts.ser";

    public static void main(String[] args) {
        ArrayList<TuningPart> parts = new ArrayList<>();

        CarStats imp1 = new CarStats(10, 0, 0, 0);
        TuningPart tp1 = new TuningPart("Sports Exhaust", 1000, "Provides a small increase in power", imp1);
        parts.add(tp1);

        CarStats imp2 = new CarStats(0, .4, 0, 0);
        TuningPart tp2 = new TuningPart("Sports Brakes", 600, "Improves effectiveness of brakes by a small amount",
                imp2);
        parts.add(tp2);

        CarStats imp3 = new CarStats(-3, 0, 0, 20);
        TuningPart tp3 = new TuningPart("Sports Fuel Tank", 800, "Makes the fuel tank slightly bigger", imp3);
        parts.add(tp3);

        CarStats imp4 = new CarStats(0, 0, 5, 0);
        TuningPart tp4 = new TuningPart("Sports Refit", 1200, "Refits the car with sturdier components", imp4);
        parts.add(tp4);

        CarStats imp5 = new CarStats(20, 0, 0, -5);
        TuningPart tp5 = new TuningPart("Sports Engine", 1800, "Swaps out the engine with a more powerful one", imp5);
        parts.add(tp5);

        CarStats imp6 = new CarStats(0, .7, 0, 0);
        TuningPart tp6 = new TuningPart("Sports Tyres", 1500, "Equips sports tyres with better handling", imp6);
        parts.add(tp6);

        CarStats imp7 = new CarStats(10, 0, 0, 10);
        TuningPart tp7 = new TuningPart("Weight Reduction I", 2000,
                "Replaces parts of the car's body with carbon fibre components", imp7);
        parts.add(tp7);

        CarStats imp8 = new CarStats(25, 0, 0, -5);
        TuningPart tp8 = new TuningPart("Racing Exhaust", 2100, "Provides a larger increase in power", imp8);
        parts.add(tp8);

        CarStats imp9 = new CarStats(0, 1, 0, 0);
        TuningPart tp9 = new TuningPart("Racing Brakes", 1800, "Greatly improves brake effectiveness", imp9);
        parts.add(tp9);

        CarStats imp10 = new CarStats(-8, 0, 0, 50);
        TuningPart tp10 = new TuningPart("Racing Fuel Tank", 2000, "Substantially increases size of fuel tank", imp10);
        parts.add(tp10);

        CarStats imp11 = new CarStats(0, 0, 12, 0);
        TuningPart tp11 = new TuningPart("Racing Refit", 2500, "Gives the car a complete refit", imp11);
        parts.add(tp11);

        CarStats imp12 = new CarStats(35, 0, 0, -10);
        TuningPart tp12 = new TuningPart("Racing Engine", 3000, "Greatly increases engine power", imp12);
        parts.add(tp12);

        CarStats imp13 = new CarStats(0, 1, 0, 0);
        TuningPart tp13 = new TuningPart("Racing Tyres", 2300, "Equips racing tyres with even better handling", imp13);
        parts.add(tp13);

        CarStats imp14 = new CarStats(20, 0, 0, 25);
        TuningPart tp14 = new TuningPart("Weight Reduction II", 4500, "Strips out all unnecessary components", imp14);
        parts.add(tp14);

        CarStats imp15 = new CarStats(15, .5, 5, 15);
        TuningPart tp15 = new TuningPart("Sports Modification", 5000,
                "Provides all-round improvements for amateur racing", imp15);
        parts.add(tp15);
        CarStats imp16 = new CarStats(30, 1, 10, 30);
        TuningPart tp16 = new TuningPart("Racing Modification", 10000,
                "Provides all-round improvements for professional racing", imp16);
        parts.add(tp16);

        DiskService.writeToDisk(PARTS_PATH, parts);
    }
}
