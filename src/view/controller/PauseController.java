package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.state.GameState;
import view.state.MenuState;

/**
 * Controller of the pauseScreen FXML file.
 */
public class PauseController implements ControllerFXML {

    @FXML
    private AnchorPane pauseRoot;

    @FXML
    private Button continueButton;

    @FXML
    private Button exitButton;
    private MainGUI manager;

    @FXML
    void continueButtonPressed(final ActionEvent event) {
        manager.getRoot().getChildren().remove(pauseRoot);
        manager.changeState(new GameState(manager));
        manager.sendViewEvent(new ViewEvent(EventType.BUTTON_CLICKED, "RESUME"));
    }

    @FXML
    void exitButtonPressed(final ActionEvent event) {
        this.manager.changeState(new MenuState(manager));
    }

    @Override
    public void initController(final MainGUI mainReference) {
        this.manager = mainReference;
    }

    @Override
    public Parent getRoot() {
        return pauseRoot;
    }

}
