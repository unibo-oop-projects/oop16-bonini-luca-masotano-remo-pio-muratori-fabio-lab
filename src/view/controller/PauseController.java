package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.state.GameState;
import view.state.MenuState;
import view.util.ViewStaticUtilities;

/**
 * Controller of the pauseScreen FXML file.
 */
public class PauseController implements ControllerFXML {

    @FXML
    private FlowPane pauseRoot;

    @FXML
    private BorderPane contents;

    @FXML
    private Button continueButton;

    @FXML
    private Button exitButton;
    private MainGUI manager;

    @FXML
    void continueButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(ViewStaticUtilities.STD_ANIMATION_DURATION, 
                pauseRoot, 
                1, 
                0,
                () -> {
                    manager.getRoot().getChildren().remove(pauseRoot);
                    manager.sendViewEvent(new ViewEvent(EventType.BUTTON_CLICKED, "RESUME"));
                });
    }

    @FXML
    void exitButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(ViewStaticUtilities.STD_ANIMATION_DURATION, 
                pauseRoot, 
                1, 
                0,
                () -> this.manager.changeState(new MenuState(manager)));
    }

    @FXML
    private void initialize() {
        ViewStaticUtilities.fadeAnimation(ViewStaticUtilities.STD_ANIMATION_DURATION, pauseRoot, 0, 1);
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
