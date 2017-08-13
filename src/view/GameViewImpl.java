package view;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import model.HitboxCircle;
import model.MovableEntity;
import view.scene.InGameScene;

/**
 * Implementation of GameView Interface;
 * provides some useful methods to handle objects and render them.
 */
public class GameViewImpl implements GameView {

    private static Set<MovableEntity> staticObjects = new HashSet<>();
    private Set<MovableEntity> dynamicObjects = new HashSet<>();

    @Override
    public void setDynamicCollection(final Set<MovableEntity> collection) {
        this.dynamicObjects = collection;
    }

    @Override
    public void setStaticCollection(final Set<MovableEntity> collection) {
        this.staticObjects = collection;
    }

    @Override
    public void renderObjects() {
        //((InGameScene) InGameScene.getScene()).draw(staticObjects, dynamicObjects);
    }

    public static Set<MovableEntity> getObjects() {
        return staticObjects;
    }

}
