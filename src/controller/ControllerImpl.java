package controller;

import java.util.Objects;
import java.util.Set;

import model.Direction;
import model.GameModel;
import model.StandardRoom;
import view.GameView;
import view.GameViewImpl;

/**
 * 
 */
public final class ControllerImpl implements Controller {

    private GameLoop gameloop;

    private final GameView gui;

    private final InputHandler observer;

    private static ControllerImpl singleton;

    private ControllerImpl() {
        gui = GameViewImpl.get();
        observer = new InputHandlerImpl();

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
        if (!Objects.isNull(gameloop)) {
            gameloop.start();
        }
    }

    @Override
    public void stopGameLoop() {
        gameloop.stop();

    }

    @Override
    public void initView() {
        gui.init(observer);

    }

    @Override
    public GameView getGameView() {
        return gui;
    }

    @Override
    public void newGame() {
        gameloop = new GameLoopImpl();
        gui.setMap(GameModel.getGameModel().getMap());
        gui.setModelSizes(StandardRoom.getWidth(), StandardRoom.getHeight());
        resumeGameLoop();

    }

    @Override
    public void exit() {
        if (!Objects.isNull(gameloop)) {
            gameloop.stop();
            save();
            // fai cose
        }

    }

    @Override
    public Set<Direction> getObserverMovements() {
        return observer.getMovements();
    }

    @Override
    public Set<Direction> getObserverShoot() {
        return observer.getShoots();
    }

    @Override
    public void gameOver() {
        gui.gameOver(false);
        observer.cleanKeys();
        gameloop.stop();

    }

}