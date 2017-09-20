package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

import controller.ButtonObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.SceneManager;
import view.controller.MenuStateController;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private MenuStateController controller;
    private List<Observer> menuObservers = new ArrayList<>(Arrays.asList(new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public MenuState() {
        controller = (MenuStateController) ResourceLoader.get().loadFXML(FxmlID.MENU);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
    }

    @Override
    public void modifyScene(final SceneManager manager) {
        manager.setStackHead(this.controller.getRoot());
    }

    @Override
    public void modifyStateStack(final Stack<ViewState> stateStack) {
        stateStack.clear();
        stateStack.push(this);
    }

    @Override
    public List<Observer> getObservers() {
        return menuObservers;
    }
}