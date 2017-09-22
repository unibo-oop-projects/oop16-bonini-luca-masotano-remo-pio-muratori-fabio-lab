package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import javafx.scene.text.TextFlow;
import view.MainGUI;
import view.state.MenuState;

public class CreditsStateController extends AbstractControllerFXML {

    @FXML private FlowPane creditsRoot;
    @FXML private BorderPane contents;
    @FXML private TextFlow movementTextFlow; 
    @FXML private Button backButton;

    @FXML
    private void backButtonPressed(final ActionEvent event) {
        super.closeAnimation(() -> MainGUI.get().popState());
    }

    @Override
    public Region getRoot() {
        return creditsRoot;
    }
}

