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
