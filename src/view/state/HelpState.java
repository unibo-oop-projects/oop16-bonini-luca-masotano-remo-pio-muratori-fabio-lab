package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import view.MainGUI;
import view.controller.HelpStateController;
import view.controller.PauseController;
import view.util.ViewStaticUtilities;

public class HelpState implements ViewState{

    private MainGUI manager;
    private HelpStateController controller;
    private List<Observer> observers = new ArrayList<Observer>(Arrays.asList(new ButtonObserver()));

    public HelpState(final MainGUI manager) {
        this.manager = manager;
        controller = (HelpStateController) ResourceLoader.get().loadFXML("/view/scene/HelpScreen.fxml");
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
