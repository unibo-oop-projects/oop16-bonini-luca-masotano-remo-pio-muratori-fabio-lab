package view;

import java.util.Set;

import model.HitboxCircle;
import model.MovableEntity;

/**
 * Manage the game view adding modifiable and unmodifiable objects and then render them.
 * Those objects contains only the strict necessary to render a Model object.
 */
public interface GameView {

    /**
     * Set the list of objects modified each frame.
     *
     * @param collection 
     *          the Set of model objects adapted to be displayed
     */
    void setDynamicCollection(Set<MovableEntity<HitboxCircle>> collection);

    /**
     * Set the list of objects modified during specific times of the game.
     *
     * @param collection 
     *          the Set of model objects adapted to be displayed
     */
    void setStaticCollection(Set<MovableEntity<HitboxCircle>> collection);

    /**
     * Each object stored in both addModifiableObject and addUnmodifiableObject need to be rendered.
     * renderObjects() is called by the Controller to communicate the need to render those objects. 
     */
    void renderObjects();

}
