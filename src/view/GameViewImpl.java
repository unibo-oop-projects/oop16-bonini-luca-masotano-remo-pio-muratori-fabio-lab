package view;

import java.util.List;
import java.util.Objects;

import controller.ModelWrapper;
import javafx.application.Application;
import model.Map;
import view.render.CanvasDrawer;
import view.render.CanvasDrawerImpl;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public final class GameViewImpl implements GameView {

    private MainGUI guiReference;
    private CanvasDrawer drawerReference;

    private static GameView singleton;
    
    private static final int STD_FPS = 60;
    private int optionFPS;

    private GameViewImpl() { 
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

    @Override
    public void init(final boolean savedGame, final double width, final double height) {
        CanvasDrawerImpl.setModelSizes(width, height);
        this.foundSavedGame(savedGame);
        Application.launch(MainGUI.class);
    }

    @Override
    public void setDynamicCollection(final List<ModelWrapper> collection) {
        drawerReference.setDynamicCollection(collection);
        drawerReference.draw();
    }

    @Override
    public void setStaticCollection(final List<ModelWrapper> collection) {
        drawerReference.setStaticCollection(collection);
    }

    @Override
    public void setPlayerLife(final double life) {
        drawerReference.setPlayerLife(life);
    }

    @Override
    public void setMap(final Map world) {
        drawerReference.setMap(world);
    }

    @Override
    public void setFPS(final int value) {
        drawerReference.setInfo(value);
    }

    @Override
    public void setGUIReference(final MainGUI mainGUI) {
        this.guiReference = mainGUI;
    }

    @Override
    public void setDrawerReference(final CanvasDrawer drawer) {
        this.drawerReference = drawer;
    }

    @Override
    public void roomChanging() {
        guiReference.receiveGameEvent("rc");
    }

    @Override
    public void gameOver(final boolean victory) {
        guiReference.receiveGameEvent("go");
    }

    @Override
    public void foundSavedGame(final boolean value) {
        MainGUI.setGameRunning(value);
    }

    @Override
    public int getFPSSelected() {
        if (Objects.isNull(this.optionFPS)) {
            return STD_FPS;
        }
        return this.optionFPS;
    }
    
    @Override
    public void setFPSSelected(int value) {
        this.optionFPS = value;
    }
}
