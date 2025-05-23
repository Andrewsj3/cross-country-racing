package seng201.team032;

import seng201.team032.gui.GameApplication;

/**
 * Default entry point class
 *
 * @author seng201 teaching team
 */
public class App {

    /**
     * Entry point which runs the javaFX application
     * Due to how JavaFX works we must call MainWindow.launchWrapper() from here,
     * trying to run MainWindow itself will cause an error
     *
     * @param args program arguments from command line
     */
    public static void main(String[] args) {
        GameApplication.launchWrapper(args);
    }
}
