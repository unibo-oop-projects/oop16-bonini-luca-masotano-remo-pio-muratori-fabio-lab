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
import view.controller.OptionsController;

public class OptionsState implements ViewState {

    private MainGUI manager;
    private OptionsController controller;
    private List<Observer> optionsObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    public OptionsState(final MainGUI manager) {
        this.manager = manager;
        controller = (OptionsController) ResourceLoader.get().loadFXML(FxmlID.OPTIONS);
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
        return this.optionsObservers;
    }
}
