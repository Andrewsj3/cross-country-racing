package seng201.team032.gui;

import seng201.team032.models.Player;

public class Controller {
    private GameApplication gameApplication;

    public void setGameApplication(GameApplication gameApplication) {
        this.gameApplication = gameApplication;
    }

    public void init() {
    }

    public GameApplication getGameApplication() {
        return gameApplication;
    }

    public Player getPlayer() {
        return gameApplication.getPlayer();
    }
}
