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
import view.controller.OptionsController;
import view.util.ViewStaticUtilities;

public class OptionsState implements ViewState {

    private MainGUI manager;
    private OptionsController controller;
    private List<Observer> optionsObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    public OptionsState(final MainGUI manager) {
        this.manager = manager;
        controller = (OptionsController) ResourceLoader.get().loadFXML("/view/scene/optionsScreen.fxml");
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
        return this.optionsObservers;
    }
}
