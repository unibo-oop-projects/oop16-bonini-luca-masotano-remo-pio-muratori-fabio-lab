package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import controller.ButtonObserver;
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
    public void modifyScene(SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return Collections.emptyList();
    }

}
