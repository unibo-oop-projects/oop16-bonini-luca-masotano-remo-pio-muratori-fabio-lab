package view.scene;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private Parent root;
    private MainGUI manager;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public GameState(final MainGUI manager) {
        this.manager = manager;
        this.manager.setGameRunning(true);

        FXMLLoader loader = new FXMLLoader();
        try {
            root =  loader.load(getClass().getResourceAsStream("/view/game/gameFXML.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        final GameStateController controller = 
                loader.<GameStateController>getController();
        controller.initData(manager);
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleKeyRelease(final KeyEvent e) {
        String custMessage = e.getCode().toString().toUpperCase();
        if (e.getCode().equals(KeyCode.ESCAPE)) {
            manager.changeState(new PauseState(manager));
            custMessage += "_GAME";
        }
        manager.sendEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
    }

    @Override
    public void handleKeyPress(final KeyEvent e) {
        manager.sendEvent(new ViewEvent(EventType.KEY_PRESSED,  e.getCode().toString().toUpperCase()));
    }

    @Override
    public void handleGameEvent(final String string) {
        if (string.equals("go")) {
            manager.setGameRunning(false);
            manager.changeState(new MenuState(manager));
        }
    }
}