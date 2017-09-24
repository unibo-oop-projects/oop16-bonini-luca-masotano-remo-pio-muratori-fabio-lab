package view.state;

import java.util.List;
import java.util.Stack;

import controller.Observer;
import javafx.event.EventHandler;
import javafx.scene.input.KeyEvent;
import view.SceneManager;

/**
 * State pattern interface.
 * 
 * It provides methods needed by the principal class to work, decoupling
 * component behavior from user, similarly to Strategy pattern.
 *
 */
public interface ViewState {

    /**
     * Provide the specific implementation of what to do when a key is released.
     * 
     * @return a specific key event handler
     */
    EventHandler<KeyEvent> getKeyEventHandler();

    /**
     * Modify the current javafx scene tree to display this state contents properly.
     * 
     * @param manager
     *            the object which provides methods to modify the scene graph
     */
    void modifyScene(SceneManager manager);

    /**
     * Modify the current state stack collection to properly set the stack head and
     * contents.
     * 
     * @param stateStack
     *            the stack containing all the recently used states
     */
    void modifyStateStack(Stack<ViewState> stateStack);

    /**
     * Provides a list of initialized observers.
     * 
     * @return a collection of observers to notify
     */
    List<Observer> getObservers();
}
