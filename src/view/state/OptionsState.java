package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.SceneManager;
import view.controller.OptionsController;

public class OptionsState implements ViewState {

    private OptionsController controller;
    private List<Observer> optionsObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    public OptionsState() {
        controller = (OptionsController) ResourceLoader.get().loadFXML(FxmlID.OPTIONS);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        System.out.println("OPTIONS");
    }

    @Override
    public void modifyScene(SceneManager manager) {
        manager.pushLayer(this.controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return this.optionsObservers;
    }
}
