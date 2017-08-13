package controller;

import java.util.Objects;

import javafx.application.Application;
import util.Log;
import view.GameView;
import view.GameViewImpl;
import view.MainGUI;

/**
 * 
 */
public final class ControllerImpl implements Controller {

    private final GameLoop gameloop = new GameLoopImpl();

    private GameView gui;

    private static ControllerImpl singleton;

    private ControllerImpl() {
        gui = new GameViewImpl();

    }

    /**
     * @return the instance of Log
     */
    public static Controller get() {
        if (Objects.isNull(singleton)) {
            singleton = new ControllerImpl();
        }
        return singleton;
    }

    /**
     * @return the gameloop
     */
    public GameLoop getGameLoop() {
        return gameloop;
    }

    @Override
    public void save() {
        // TODO Auto-generated method stub

    }

    @Override
    public void startGameLoop() {
        gameloop.start();

    }

    @Override
    public void stopGameLoop() {
        gameloop.stop();

    }

    @Override
    public void initView() {
        Application.launch(MainGUI.class);

    }

    @Override
    public GameView getGameView() {

        return gui;
    }

}