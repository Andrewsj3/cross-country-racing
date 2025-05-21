package seng201.team032;

import seng201.team032.models.Car;
import seng201.team032.models.CarStats;
import seng201.team032.services.DiskService;

/**
 * Utility class for creating cars. Note that cars (should be) ordered from worst to best performance.
 */
public class MakeCars {
    public static final String CARS_PATH = "src/main/resources/cars/";

    public static void main(String[] args) {
        // For races 1 and 2
        CarStats car1Base = new CarStats(180, 6.5, 70, 130);
        CarStats car1Max = new CarStats(225, 8, 85, 170);
        Car car1 = new Car("Kei Car", 3000, car1Base, car1Max);
        DiskService.writeToDisk(CARS_PATH + "car1.ser", car1);

        CarStats car2Base = new CarStats(200, 6.9, 74, 150);
        CarStats car2Max = new CarStats(265, 8.3, 88, 200);
        Car car2 = new Car("Station Wagon", 5000, car2Base, car2Max);
        DiskService.writeToDisk(CARS_PATH + "car2.ser", car2);

        // For races 3 and 4
        CarStats car3Base = new CarStats(240, 7.5, 80, 200);
        CarStats car3Max = new CarStats(290, 8.8, 90, 245);
        Car car3 = new Car("Tuning Car", 7500, car3Base, car3Max);
        DiskService.writeToDisk(CARS_PATH + "car3.ser", car3);

        CarStats car4Base = new CarStats(260, 8, 88, 220);
        CarStats car4Max = new CarStats(300, 9.2, 97, 265);
        Car car4 = new Car("Sports Car", 10000, car4Base, car4Max);
        DiskService.writeToDisk(CARS_PATH + "car4.ser", car4);

        // For races 5 and 6
        CarStats car5Base = new CarStats(290, 8.8, 92, 250);
        CarStats car5Max = new CarStats(320, 10, 100, 270);
        Car car5 = new Car("Supercar", 15000, car5Base, car5Max);
        DiskService.writeToDisk(CARS_PATH + "car5.ser", car5);

        CarStats car6Base = new CarStats(340, 9.3, 95, 280);
        CarStats car6Max = new CarStats(380, 10, 100, 350);
        Car car6 = new Car("LMP", 20000, car6Base, car6Max);
        DiskService.writeToDisk(CARS_PATH + "car6.ser", car6);
    }
}
