package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
import view.controller.MenuStateController;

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
        controller = (MenuStateController) ResourceLoader.get().loadFXML(FxmlID.MENU);
        controller.initController(manager);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        System.out.println("MENU");
    }

    @Override
    public void modifyScene() {
        SceneManager.get().setStackHead(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return menuObservers;
    }
}