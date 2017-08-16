package view.scene;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import view.MainGUI;

/**
 * Input manager during game.
 * View side of the View-Controller Observer.
 */
public class InGameEventHandler {

    /**
     * Initialize the object and provide key input handling.
     * @param scene
     *                  needed to link events to the scene.
     */
    public InGameEventHandler(final Scene scene) {
        scene.setOnKeyPressed(e-> {
            if (e.getCode() != KeyCode.ESCAPE) {
                MainGUI.get().addKey(e.getCode());
            } else {
                MainGUI.get().sendAction("stop");
                MainGUI.get().getStage().setScene(new PauseScene());
            }
        });
        scene.setOnKeyReleased(e-> {
            MainGUI.get().removeKey(e.getCode());

        });
    }
}
