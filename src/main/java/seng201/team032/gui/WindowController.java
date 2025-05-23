package seng201.team032.gui;

import seng201.team032.models.Player;

/**
 * Superclass for window controllers. This class is concrete so it can be used
 * as a no-op controller.
 *
 * @author jkr81
 */
public class WindowController {
    private GameApplication gameApplication;

    /**
     * Sets the {@link GameApplication}
     *
     * @param gameApplication the application
     */
    public void setGameApplication(GameApplication gameApplication) {
        this.gameApplication = gameApplication;
    }

    /**
     * Called by {@link GameApplication} so the controller can do any work
     * needed after the <code>GameApplication</code> has been set.
     */
    public void init() {
    }

    /**
     * Gets the {@link GameApplication}
     *
     * @return the application
     */
    public GameApplication getGameApplication() {
        return gameApplication;
    }

    /**
     * Gets the Player
     *
     * @return the player
     */
    public Player getPlayer() {
        return gameApplication.getPlayer();
    }
}
