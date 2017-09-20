package view.state;

import java.util.Collections;
import java.util.List;
import java.util.Stack;

import controller.Observer;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.SceneManager;
import view.controller.CreditsStateController;

public class CreditsState implements ViewState{

    private CreditsStateController controller;

    /**
     * Set the parent contents.
     */
    public CreditsState() {
        controller = (CreditsStateController) ResourceLoader.get().loadFXML(FxmlID.CREDITS);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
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
        return Collections.emptyList();
    }

}
