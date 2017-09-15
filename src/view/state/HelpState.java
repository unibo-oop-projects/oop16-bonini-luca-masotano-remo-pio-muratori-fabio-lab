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
import view.controller.HelpStateController;

public class HelpState implements ViewState{

    private HelpStateController controller;
    private List<Observer> observers = new ArrayList<Observer>(Arrays.asList(new ButtonObserver()));

    public HelpState() {
        controller = (HelpStateController) ResourceLoader.get().loadFXML(FxmlID.HELP);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        System.out.println("HELP");
    }

    @Override
    public void modifyScene(SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
