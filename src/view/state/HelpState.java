package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
import view.controller.HelpStateController;
import view.controller.PauseController;
import view.util.ViewStaticUtilities;

public class HelpState implements ViewState{

    private MainGUI manager;
    private HelpStateController controller;
    private List<Observer> observers = new ArrayList<Observer>(Arrays.asList(new ButtonObserver()));

    public HelpState(final MainGUI manager) {
        this.manager = manager;
        controller = (HelpStateController) ResourceLoader.get().loadFXML(FxmlID.HELP);
        controller.initController(manager);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        System.out.println("HELP");
    }

    @Override
    public void modifyScene() {
        SceneManager.get().pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
