package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.SceneManager;
import view.controller.CreditsStateController;
import view.controller.GameOverStateController;

public class GameOverState implements ViewState{

    private GameOverStateController controller;
    private List<Observer> observers = new ArrayList<>(Arrays.asList(new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public GameOverState() {
        controller = (GameOverStateController) ResourceLoader.get().loadFXML(FxmlID.GAME_OVER);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
    }

    @Override
    public void modifyScene(final SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
