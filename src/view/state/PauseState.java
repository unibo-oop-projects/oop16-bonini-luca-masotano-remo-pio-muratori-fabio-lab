package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import controller.event.KeyEvent.KeyEventType;
import controller.event.KeyEventImpl;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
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
        if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            MainGUI.get().sendViewEvent(new KeyEventImpl(e.getCode().toString(), KeyEventType.KEY_PRESSED, "PAUSE"));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                MainGUI.get().popState();
            }
            MainGUI.get().sendViewEvent(new KeyEventImpl(e.getCode().toString(), KeyEventType.KEY_RELEASED, "PAUSE"));
        }
    }

    @Override
    public void modifyScene(final SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public void modifyStateStack(final Stack<ViewState> stateStack) {
        stateStack.push(this);
    }

    @Override
    public List<Observer> getObservers() {
        return this.pauseObservers;
    }
}