package seng201.team032;

import java.io.File;

public class MakeAll {
    public static void main(String[] args) {

        System.out.println("Output directory: " + new File(".").getAbsolutePath() + "/src/main/resources");
        System.out.println("Making cars");
        MakeCars.main(args);
        System.out.println("Making tuning parts");
        MakeParts.main(args);
        System.out.println("Making routes");
        MakeRoutes.main(args);
        System.out.println("Making races");
        MakeRaces.main(args);
    }
}
