package view.state;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public PauseState(final MainGUI manager) {
        this.manager = manager;
        FXMLLoader loader = new FXMLLoader();
        try {
            loader.load(getClass().getResourceAsStream("/view/scene/PauseScreenFXML.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.controller = loader.<PauseController>getController();
        this.controller.initController(manager);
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
                manager.getRoot().getChildren().remove(controller.getRoot());
                manager.changeState(new GameState(manager));
                custMessage += "_PAUSE";
            }
            manager.sendViewEvent(new ViewEvent(EventType.KEY_RELEASED, custMessage));
        }
    }

    @Override
    public void modifySceneTree() {
        manager.getRoot().getChildren().add(controller.getRoot());
    }
}