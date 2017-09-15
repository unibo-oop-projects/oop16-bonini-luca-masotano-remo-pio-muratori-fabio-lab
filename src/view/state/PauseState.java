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
import view.controller.PauseController;

/**
 * Contains the behavior of the pause scene.
 */
public class PauseState implements ViewState {

    private PauseController controller;
    private List<Observer> pauseObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public PauseState() {
        controller = (PauseController) ResourceLoader.get().loadFXML(FxmlID.PAUSE);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        System.out.println("PAUSE");
        if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            MainGUI.get().sendViewEvent(new ViewEvent(EventType.KEY_PRESSED, e.getCode().toString().toUpperCase()));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            String custMessage = e.getCode().toString().toUpperCase();
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                MainGUI.get().pushState(new GameState());
                custMessage += "_PAUSE";
            }
            MainGUI.get().sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }
    }

    @Override
    public void modifyScene(SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return this.pauseObservers;
    }
}