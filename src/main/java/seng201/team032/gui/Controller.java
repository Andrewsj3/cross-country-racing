package seng201.team032.gui;

import seng201.team032.models.Player;

public abstract class Controller {
    private GameApplication gameApplication;

    public void init(GameApplication gameApplication) {
        this.gameApplication = gameApplication;
    }

    public GameApplication getGameApplication() {
        return gameApplication;
    }

    public Player getPlayer() {
        return gameApplication.getPlayer();
    }
}