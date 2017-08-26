package view.scene;

import javafx.scene.Parent;
import javafx.scene.input.KeyEvent;

/**
 * State pattern interface.
 * 
 * It provides only methods needed by the main class (MainGUI) to work, decoupling component behavior from user,
 * similarly to Strategy pattern.
 *
 */
public interface ViewState {

    /**
     * Provide the specific implementation of a scene node tree to the main class.
     * 
     * @return the scene tree.
     */
    Parent getRoot();

    /**
     * Provide the specific implementation of what to do when a key is released.
     * 
     * @param e
     *          the specific KeyEvent to manage.
     */
    void handleKeyRelease(KeyEvent e);

    /**
     * Provide the specific implementation of what to do when a key is pressed.
     * 
     * @param e
     *          the specific KeyEvent to manage.
     */
    void handleKeyPress(KeyEvent e);

    /**
     * Provides a game event handling implementation.
     * 
     * @param string
     *          the specific game event
     */
    void handleGameEvent(String string);
}
