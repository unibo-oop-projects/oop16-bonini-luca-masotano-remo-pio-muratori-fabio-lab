package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.controller.MenuStateController;
import view.util.ViewStaticUtilities;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private MainGUI manager;
    private MenuStateController controller;
    private List<Observer> menuObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object.
     */
    public MenuState(final MainGUI manager) {
        this.manager = manager;

        controller = (MenuStateController) ViewStaticUtilities.get().loadFXML("/view/scene/menuScreen.fxml", manager);
    }

    @Override
    public void handleGameEvent(final String string) {

    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {

    }

    @Override
    public void modifyScene() {
        ViewStaticUtilities.wipeSceneTree(manager);
        this.manager.getRoot().getChildren().add(controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return menuObservers;
    }
}