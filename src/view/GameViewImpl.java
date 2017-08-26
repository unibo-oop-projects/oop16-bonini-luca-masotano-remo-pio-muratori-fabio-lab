package view;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import controller.InputHandler;
import controller.ModelWrapper;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import model.Map;
import view.render.CanvasDrawerImpl;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public final class GameViewImpl implements GameView {

    private double playerLife;
    private Map worldMap;

    private List<ModelWrapper> staticObsObj;
    private MainGUI guiReference;

    private static GameView singleton;

    private GameViewImpl() { 
    }

    @Override
    public void setDynamicCollection(final List<ModelWrapper> collection) {
        Platform.runLater(() -> CanvasDrawerImpl.getSingleton().drawRoom(Collections.unmodifiableList(staticObsObj), 
            Collections.unmodifiableList(collection), playerLife));
    }

    @Override
    public void setStaticCollection(final List<ModelWrapper> collection) {
        CanvasDrawerImpl.getSingleton().drawMap(worldMap);
        this.staticObsObj = Collections.unmodifiableList(collection);
    }

    @Override
    public void init(final InputHandler observer) {
        MainGUI.setObserver(observer);
        Application.launch(MainGUI.class);
    }

    @Override
    public void setModelSizes(final double width, final double height) {
        CanvasDrawerImpl.getSingleton().setScale(width, height);
    }

    @Override
    public void setPlayerLife(final double life) {
        this.playerLife = life;
    }

    @Override
    public void setMap(final Map world) {
        this.worldMap = world;
    }

    @Override
    public void setFPS(final int value) {
        //this.guiReference.showInfo(value);
    }

    @Override
    public void setGUIReference(final MainGUI mainGUI) {
        this.guiReference = mainGUI;
    }

    @Override
    public void roomChanging() {
        guiReference.receiveGameEvent("rc");
    }

    @Override
    public void gameOver(final boolean victory) {
        guiReference.receiveGameEvent("go");
    }

    /**
     * Provides the lazy singleton of this class.
     * @return
     *          the singleton of this class
     */
    public static GameView get() {
        if (Objects.isNull(singleton)) {
            singleton = new GameViewImpl();
        }
        return singleton;
    }
}
