package view.state;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import controller.ButtonObserver;
import controller.KeyObserver;
import controller.Observer;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import util.ResourceLoader;
import util.ResourceLoader.FxmlID;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.controller.PauseController;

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
        controller = (PauseController) ResourceLoader.get().loadFXML(FxmlID.PAUSE);
        controller.initController(manager);
    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {
        if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
            manager.sendViewEvent(new ViewEvent(EventType.KEY_PRESSED, e.getCode().toString().toUpperCase()));
        } else if (e.getEventType().equals(KeyEvent.KEY_RELEASED)) {
            String custMessage = e.getCode().toString().toUpperCase();
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                manager.changeState(new GameState(manager));
                custMessage += "_PAUSE";
            }
            manager.sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }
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
        return this.pauseObservers;
    }
}