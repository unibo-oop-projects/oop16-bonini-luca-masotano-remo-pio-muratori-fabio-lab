package view.controller;

import java.util.Arrays;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import javafx.scene.text.TextFlow;
import view.MainGUI;

public class CreditsStateController extends AbstractControllerFXML {

    @FXML private FlowPane creditsRoot;
    @FXML private BorderPane contents;
    @FXML private TextFlow movementTextFlow; 
    @FXML private Button backButton;

    @FXML
    void backButtonPressed(final ActionEvent event) {
        MainGUI.get().popState();
    }

    @Override
    public Region getRoot() {
        return creditsRoot;
    }
    
    public void initialize() {
    }

}

