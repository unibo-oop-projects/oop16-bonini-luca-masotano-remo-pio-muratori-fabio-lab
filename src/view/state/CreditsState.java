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
        controller = (CreditsStateController) ResourceLoader.get().loadFXML(FxmlID.CREDITS);
        controller.initController(manager);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {

    }

    @Override
    public void modifyScene(final Stage stage) {
        StackPane root = new StackPane();
        root.getChildren().add(stage.getScene().getRoot());
        root.getChildren().add(controller.getRoot());
        stage.getScene().setRoot(root);
    }

    @Override
    public List<Observer> getObservers() {
        return observers;
    }

}
