package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import util.ResourceLoader;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.controller.PauseController;
import view.util.ViewStaticUtilities;

/**
 * Contains the behavior of the pause scene.
 */
public class PauseState implements ViewState {

    private MainGUI manager;
    private PauseController controller;
    private List<Observer> pauseObservers = new ArrayList<>(Arrays.asList(new KeyObserver(), new ButtonObserver()));

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public PauseState(final MainGUI manager) {
        this.manager = manager;
        controller = (PauseController) ResourceLoader.get().loadFXML("/view/scene/PauseScreen.fxml");
        controller.initController(manager);
    }

    @Override
    public void handleGameEvent(final String string) {

    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            manager.sendViewEvent(new ViewEvent(EventType.KEY_PRESSED, e.getCode().toString().toUpperCase()));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            String custMessage = e.getCode().toString().toUpperCase();
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                manager.previousState();
                custMessage += "_PAUSE";
            }
            manager.sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }
    }

    @Override
    public void modifyScene() {
        manager.getRoot().getChildren().add(controller.getRoot());
    }

    @Override
    public List<Observer> getObservers() {
        return this.pauseObservers;
    }
}