package view;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import controller.InputHandler;
import controller.ModelWrapper;
import javafx.application.Application;
import javafx.application.Platform;
import model.Map;
import view.render.CanvasDrawer;
import view.render.CanvasDrawerImpl;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public final class GameViewImpl implements GameView {

    private Set<ModelWrapper> staticObjects = new HashSet<>();
    private Set<ModelWrapper> dynamicObjects = new HashSet<>();
    
    private CanvasDrawer DRAWER;
    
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
        Platform.runLater(() -> CanvasDrawerImpl.getSingleton().draw(getStaticCollection(), getDynamicCollection()));
    }

    @Override
    public void setStaticCollection(final Set<ModelWrapper> collection) {
        this.staticObjects = collection;
    }

    private Set<ModelWrapper> getStaticCollection() {
        return staticObjects;
    }

    private Set<ModelWrapper> getDynamicCollection() {
        return dynamicObjects;
    }

    @Override
    public void init(final InputHandler observer) {
        MainGUI.setObserver(observer);
        Application.launch(MainGUI.class);
    }

    @Override
    public void setModelSizes(double width, double height) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setPlayerLife(double life) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setMap(int currentRoom, Map world) {
        // TODO Auto-generated method stub
        
    }

}
