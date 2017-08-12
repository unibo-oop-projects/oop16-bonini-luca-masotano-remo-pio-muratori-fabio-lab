package view;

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

    private Set<MovableEntity<HitboxCircle>> staticObjects = new HashSet<>();
    private Set<MovableEntity<HitboxCircle>> dynamicObjects = new HashSet<>();

    @Override
    public void setDynamicCollection(final Set<MovableEntity<HitboxCircle>> collection) {
        this.dynamicObjects = collection;
    }

    @Override
    public void setStaticCollection(final Set<MovableEntity<HitboxCircle>> collection) {
        this.staticObjects = collection;
    }

    @Override
    public void renderObjects() {
        ((InGameScene) InGameScene.getScene()).draw(staticObjects, dynamicObjects);
    }

}
