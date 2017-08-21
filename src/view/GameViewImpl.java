package view;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import controller.InputHandler;
import controller.ModelWrapper;
import javafx.application.Application;
import javafx.application.Platform;
import view.render.CanvasDrawer;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public final class GameViewImpl implements GameView {

    private static Set<ModelWrapper> staticObjects = new HashSet<>();
    private static Set<ModelWrapper> dynamicObjects = new HashSet<>();
    private static GameView singleton;

    private GameViewImpl() { }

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
    public void setDynamicCollection(final Set<ModelWrapper> collection) {
        this.dynamicObjects = collection;
        //TEMP
        Platform.runLater(() -> CanvasDrawer.getSingleton().draw());
    }

    @Override
    public void setStaticCollection(final Set<ModelWrapper> collection) {
        this.staticObjects = collection;
    }

    /**
     * Provides a collection objects with only the necessary to be displayed. 
     * @return 
     *          a collection made of both staticObjects and dynamicObjects.
     */
    public static Set<ModelWrapper> getStaticCollection() {
        return staticObjects;
    }
    public static Set<ModelWrapper> getDynamicCollection() {
        return dynamicObjects;
    }

    @Override
    public void init(final InputHandler observer) {
        MainGUI.setObserver(observer);
        Application.launch(MainGUI.class);
    }

}
