package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import javafx.scene.text.TextFlow;
import view.MainGUI;

/**
 * Controller of the HelpState displayed contents.
 */
public class HelpStateController extends AbstractControllerFXML {

    @FXML private FlowPane helpRoot;
    @FXML private BorderPane contents;
    @FXML private TextFlow movementTextFlow;
    @FXML private TextFlow shootingTextFlow;
    @FXML private TextFlow goalTextFlow;
    @FXML private Button backButton;

    @FXML
    void backButtonPressed(final ActionEvent event) {
        super.closeAnimation(() -> MainGUI.get().popState());
    }

    @Override
    public Region getRoot() {
        return helpRoot;
    }

}
