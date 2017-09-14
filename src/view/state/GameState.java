package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import util.Log;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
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
    private List<Observer> gameObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public GameState(final MainGUI manager) {
        this.manager = manager;
        controller = (GameStateController) ResourceLoader.get().loadFXML(FxmlID.GAME);
        controller.initController(manager);
    }

    public void handleGameEvent(final String string) {
        /*if (string.equals("go")) {
            manager.changeState(new MenuState(manager));
        } else if (string.equals("rc")) {

        }*/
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
    public void modifyScene() {
        SceneManager.get().pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return this.gameObservers;
    }
}