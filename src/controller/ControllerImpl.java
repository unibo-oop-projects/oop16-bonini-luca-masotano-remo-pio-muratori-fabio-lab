package controller;

import java.util.Objects;

import view.GameView;
import view.GameViewImpl;

/**
 * 
 */
public final class ControllerImpl implements Controller {

    private GameLoop gameloop;

    private final GameView gui;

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

    @Override
    public void save() {
        // TODO Auto-generated method stub

    }

    @Override
    public void resumeGameLoop() {
        gameloop.start();

    }

    @Override
    public void stopGameLoop() {
        gameloop.stop();

    }

    @Override
    public void initView() {
        gui.init();

    }

    @Override
    public GameView getGameView() {

        return gui;
    }

    @Override
    public void newGame() {
        gameloop = new GameLoopImpl();
        resumeGameLoop();

    }

    @Override
    public void exit() {
        gameloop.stop();

        // fai cose

    }

}