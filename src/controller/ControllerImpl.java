package controller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import model.Direction;
import model.GameModel;
import model.StandardRoom;
import util.Log;
import view.GameView;
import view.GameViewImpl;

/**
 * 
 */
public final class ControllerImpl implements Controller {

    private GameLoop gameloop;

    private final GameView gui;

    private static ControllerImpl singleton;

    private Set<Direction> movements = new HashSet<>();
    private Set<Direction> shoots = new HashSet<>();

    private ControllerImpl() {
        gui = GameViewImpl.get();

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
    public void save(final GameModel gm) {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutput out = null;
        try {
            out = new ObjectOutputStream(bos);
            out.writeObject(gm);
            out.flush();
            byte[] data = bos.toByteArray();
            Files.write(Paths.get("save.bin"), data, StandardOpenOption.CREATE);
            bos.close();
            gui.foundSavedGame(true);
        } catch (IOException e) {
            Log.getLog().write(e.getMessage());
            System.err.println(e);
        }
    }

    @Override
    public void resumeGameLoop() {
        if (!Objects.isNull(gameloop)) {
            gameloop.start();
        }
    }

    @Override
    public void stopGameLoop() {
        this.cleanKeys();
        gameloop.stop();

    }

    @Override
    public void initView() {
        gui.init();
        gui.foundSavedGame(isASavedGame());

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
        }

    }

    @Override
    public Set<Direction> getObserverMovements() {
        return movements;
    }

    @Override
    public Set<Direction> getObserverShoot() {
        return shoots;
    }

    @Override
    public void gameOver() {
        gui.gameOver(false);
        cleanKeys();
        gameloop.stop();

    }

    private void cleanKeys() {
        movements.clear();
        shoots.clear();

    }

    @Override
    public void loadGame() {
        if (isASavedGame()) {

            try {
                ByteArrayInputStream bis = new ByteArrayInputStream(Files.readAllBytes(Paths.get("save.bin")));
                ObjectInput in = null;
                in = new ObjectInputStream(bis);
                GameModel gm = (GameModel) in.readObject();
                gameloop = new GameLoopImpl(gm);
                gui.setMap(GameModel.getGameModel().getMap());
                gui.setModelSizes(StandardRoom.getWidth(), StandardRoom.getHeight());
                resumeGameLoop();

            } catch (IOException e) {
                e.printStackTrace();

            } catch (ClassNotFoundException e) {
                e.printStackTrace();

            }
        }

    }

    @Override
    public void addMovements(final Direction d) {
        movements.add(d);

    }

    @Override
    public void addShoots(final Direction d) {
        shoots.add(d);

    }

    @Override
    public void removeMovements(final Direction d) {
        movements.remove(d);

    }

    @Override
    public void removeShoots(final Direction d) {
        shoots.remove(d);

    }

    @Override
    public boolean isASavedGame() {
        if (Files.exists(Paths.get("save.bin"))) {
            return true;
        }
        return false;

    }

}