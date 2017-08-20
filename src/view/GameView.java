package view;

import java.util.Set;

import controller.InputHandler;
import controller.ModelWrapper;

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
    void setDynamicCollection(Set<ModelWrapper> collection);

    /**
     * Set the list of objects modified during specific times of the game.
     *
     * @param collection 
     *          the Set of model objects adapted to be displayed
     */
    void setStaticCollection(Set<ModelWrapper> collection);

    /**
     * Initialize the view.
     * 
     * @param observer
     *          the view to controller comunication is managed by the
     */
    void init(InputHandler observer);
}
