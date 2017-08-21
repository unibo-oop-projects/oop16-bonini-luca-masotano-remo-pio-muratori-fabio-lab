package view;

import java.util.Set;

import controller.InputHandler;
import controller.ModelWrapper;

/**
 * Manage the game view providing methods used by the controller.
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
     *          the view to controller communication is managed by this object
     */
    void init(InputHandler observer);
}
