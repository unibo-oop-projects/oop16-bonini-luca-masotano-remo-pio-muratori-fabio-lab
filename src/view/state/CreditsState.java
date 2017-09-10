package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import view.MainGUI;
import view.controller.CreditsStateController;
import view.util.ViewStaticUtilities;

public class CreditsState implements ViewState{

    private MainGUI manager;
    private CreditsStateController controller;
    private List<Observer> observers = new ArrayList<>(Arrays.asList(new ButtonObserver()));

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public CreditsState(final MainGUI manager) {
        this.manager = manager;
        controller = (CreditsStateController) ResourceLoader.get().loadFXML("/view/scene/CreditsScreen.fxml");
        controller.initController(manager);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {

    }

    @Override
    public void handleGameEvent(final String string) {

    }

    @Override
    public void modifyScene() {
        this.manager.getRoot().getChildren().add(controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
