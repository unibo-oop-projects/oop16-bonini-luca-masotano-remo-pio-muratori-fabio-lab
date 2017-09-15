package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.SceneManager;
import view.controller.CreditsStateController;
import view.util.ViewStaticUtilities;

public class CreditsState implements ViewState{

    private CreditsStateController controller;
    private List<Observer> observers = new ArrayList<>(Arrays.asList(new ButtonObserver()));

    /**
     * Set the parent contents.
     */
    public CreditsState() {
        controller = (CreditsStateController) ResourceLoader.get().loadFXML(FxmlID.CREDITS);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        System.out.println("CREDITS");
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
