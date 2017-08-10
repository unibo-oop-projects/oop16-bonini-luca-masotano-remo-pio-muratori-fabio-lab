package view;

import java.util.Set;
import java.util.TreeSet;

import view.scene.InGameScene;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public class GameViewImpl implements GameView {

    private Set<Object> staticObjects;
    private Set<Object> dynamicObjects;

    @Override
    public void setDynamicCollection(final Set collection) {
        this.dynamicObjects = collection;
    }

    @Override
    public void setStaticCollection(final Set collection) {
        this.staticObjects = collection;
    }

    @Override
    public void renderObjects() {
        ((InGameScene) InGameScene.getScene()).draw(staticObjects, dynamicObjects);
    }

}
