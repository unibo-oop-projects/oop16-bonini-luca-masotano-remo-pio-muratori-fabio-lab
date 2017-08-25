package view;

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
import view.scene.MenuState;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public final class GameViewImpl implements GameView {

    private double playerLife;
    private Map worldMap;

    private ObservableList<ModelWrapper> staticObsObj = FXCollections.observableArrayList();
    private ObservableList<ModelWrapper> dynamicObsObj = FXCollections.observableArrayList();
    private MainGUI guiReference;

    private static GameView singleton;

    private GameViewImpl() { 
        this.staticObsObj.addListener(new ListChangeListener<ModelWrapper>() {
            @Override
            public void onChanged(final Change<? extends ModelWrapper> c) {
                if (staticObsObj.size() != 0) {
                    //Platform.runLater(() -> CanvasDrawerImpl.getSingleton().draw(staticObjects, dynamicObjects, playerLife, worldMap));
                }
            }
        });

        this.dynamicObsObj.addListener(new ListChangeListener<ModelWrapper>() {
            @Override
            public void onChanged(final Change<? extends ModelWrapper> c) {
                if (dynamicObsObj.size() != 0) {
                    Platform.runLater(() -> CanvasDrawerImpl.getSingleton().draw(staticObsObj, dynamicObsObj, playerLife, worldMap));
                }
            }
        });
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
    public void setDynamicCollection(final List<ModelWrapper> collection) {
        this.dynamicObsObj.clear();
        this.dynamicObsObj.addAll(collection);
    }

    @Override
    public void setStaticCollection(final List<ModelWrapper> collection) {
        this.staticObsObj.clear();
        this.staticObsObj.addAll(collection);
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
    public void gameStarted() {
        guiReference.receiveGameEvent("gs");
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
    public void gameResumed() {
        guiReference.receiveGameEvent("r");
    }
}
