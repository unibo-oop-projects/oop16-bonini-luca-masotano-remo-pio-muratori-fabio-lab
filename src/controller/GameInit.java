package controller;

import javafx.application.Application;
import view.MainGUI;

/**
 * Main class where the game is launched.
 */
public final class GameInit {

    private GameInit() {

    }

    /**
     * Launches the game.
     * 
     * @param args
     *            useless
     */
    public static void main(final String[] args) {
        Application.launch(MainGUI.class, args);
        new GameControllerImpl().start();
    }

}
