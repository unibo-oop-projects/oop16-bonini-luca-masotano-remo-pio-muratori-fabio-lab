package view.state;

import java.util.List;

import controller.Observer;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;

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
     * @param stage 
     */
    void modifyScene(Stage stage);

    /**
     * Provides a list of initialized observers.
     * 
     * @return
     *          a collection of controller.Observers
     */
    List<Observer> getObservers();
}
