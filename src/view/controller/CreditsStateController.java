package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import javafx.scene.text.TextFlow;
import view.MainGUI;
import view.state.MenuState;

public class CreditsStateController implements ControllerFXML {

    @FXML
    private FlowPane creditsRoot;

    @FXML
    private BorderPane contents;

    @FXML
    private TextFlow movementTextFlow;

    @FXML
    private Button backButton;

    private MainGUI manager;

    @FXML
    void backButtonPressed(final ActionEvent event) {
        this.manager.changeState(new MenuState(manager));
    }

    @Override
    public void initController(final MainGUI mainReference) {
        this.manager = mainReference;
    }

    @Override
    public Region getRoot() {
        return creditsRoot;
    }

}

