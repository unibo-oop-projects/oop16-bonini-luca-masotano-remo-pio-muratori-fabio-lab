package view.state;

import java.util.List;
import java.util.Stack;

import controller.Observer;
import javafx.scene.input.KeyEvent;
import view.SceneManager;

/**
 * State pattern interface.
 * 
 * It provides only methods needed by the main class (MainGUI) to work, decoupling component behavior from user,
 * similarly to Strategy pattern.
 *
 */
public interface ViewState {

    /**
     * Provide the specific implementation of what to do when a key is released.
     * 
     * @param e
     *          the specific KeyEvent to manage.
     */
    void handleKeyEvent(KeyEvent e);

    /**
     * Modify the current javafx scene tree to display this state contents properly.
     * 
     * @param manager
     *          the object which provides methods to modify the scene graph
     */
    void modifyScene(SceneManager manager);

    /**
     * Modify the current state stack collection to properly set the stack head and contents.
     * 
     * @param stateStack
     *          the stack containing all the recently used states
     */
    void modifyStateStack(Stack<ViewState> stateStack);

    /**
     * Provides a list of initialized observers.
     * 
     * @return
     *          a collection of controller.Observers
     */
    List<Observer> getObservers();
}
