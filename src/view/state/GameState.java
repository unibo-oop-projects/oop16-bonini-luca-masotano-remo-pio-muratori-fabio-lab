package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.controller.GameStateController;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private GameStateController controller;
    private List<Observer> gameObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public GameState() {
        controller = (GameStateController) ResourceLoader.get().loadFXML(FxmlID.GAME);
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
            MainGUI.get().sendViewEvent(new ViewEvent(EventType.KEY_PRESSED,  e.getCode().toString().toUpperCase()));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            String custMessage = e.getCode().toString().toUpperCase();
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                MainGUI.get().pushState(new PauseState());
                custMessage += "_GAME";
            }
            MainGUI.get().sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }

        if (e.getCode().equals(KeyCode.TAB) && e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            this.controller.resizeMap(true);
        }

        if (e.getCode().equals(KeyCode.TAB) && e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            this.controller.resizeMap(false);
        }
    }

    @Override
    public void modifyScene(SceneManager manager) {
        manager.setStackHead(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return this.gameObservers;
    }
}