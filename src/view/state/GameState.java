package view.state;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.controller.GameStateController;
import view.util.ViewStaticUtilities;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private MainGUI manager;
    private GameStateController controller;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public GameState(final MainGUI manager) {
        this.manager = manager;

        controller = (GameStateController) ViewStaticUtilities.get().loadFXML("/view/scene/gameScreen.fxml", manager);
    }

    @Override
    public void handleGameEvent(final String string) {
        if (string.equals("go")) {
            manager.changeState(new MenuState(manager));
        } else if (string.equals("rc")) {
            controller.roomChange();
        }
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            manager.sendViewEvent(new ViewEvent(EventType.KEY_PRESSED,  e.getCode().toString().toUpperCase()));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            String custMessage = e.getCode().toString().toUpperCase();
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                manager.changeState(new PauseState(manager));
                custMessage += "_GAME";
            }
            manager.sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }
    }

    @Override
    public void modifySceneTree() {
        ViewStaticUtilities.wipeSceneTree(manager);
        this.manager.getRoot().getChildren().add(controller.getRoot());
    }
}