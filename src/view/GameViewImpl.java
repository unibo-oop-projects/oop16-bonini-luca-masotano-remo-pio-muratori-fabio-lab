package view;

import java.util.HashSet;
import java.util.Set;

import controller.ModelWrapper;
import model.MovableEntity;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public class GameViewImpl implements GameView {

    private static Set<ModelWrapper> staticObjects = new HashSet<>();
    private static Set<ModelWrapper> dynamicObjects = new HashSet<>();

    @Override
    public void setDynamicCollection(final Set<ModelWrapper> collection) {
        this.dynamicObjects = collection;
    }

    @Override
    public void setStaticCollection(final Set<ModelWrapper> collection) {
        this.staticObjects = collection;
    }

    public static Set<ModelWrapper> getObjects() {
        return dynamicObjects;
    }

}
