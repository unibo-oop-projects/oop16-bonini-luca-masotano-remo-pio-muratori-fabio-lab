package view.controller;

import java.util.Arrays;

import controller.event.ButtonEventImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import view.MainGUI;
import view.state.MenuState;
import view.util.ViewStaticUtilities;

/**
 * Controller of the pauseScreen FXML file.
 */
public class PauseController extends AbstractControllerFXML {
    @FXML private FlowPane pauseRoot;
    @FXML private BorderPane contents;
    @FXML private Button continueButton;
    @FXML private Button exitButton;

    @FXML
    private void continueButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(pauseRoot, 1, 0,
                () -> {
                    MainGUI.get().popState();
                    MainGUI.get().sendViewEvent(new ButtonEventImpl(continueButton.getText().toUpperCase(), "PAUSE"));
                });
    }

    @FXML
    private void exitButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(pauseRoot, 1, 0, 
                () -> MainGUI.get().pushState(new MenuState()));
    }

    @FXML
    private void initialize() {
        super.setButtonCommonBehaviour(Arrays.asList(continueButton, exitButton), "PAUSE");
        ViewStaticUtilities.fadeAnimation(pauseRoot, 0, 1);
    }

    @Override
    public Region getRoot() {
        return pauseRoot;
    }

}
