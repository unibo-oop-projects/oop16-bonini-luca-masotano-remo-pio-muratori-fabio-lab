package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.text.TextFlow;
import view.ViewManagerImpl;

/**
 * Controller of the HelpScreen FXML file.
 */
public class HelpSceneController extends AbstractControllerFXML {

    @FXML private BorderPane contents;
    @FXML private TextFlow movementTextFlow;
    @FXML private TextFlow shootingTextFlow;
    @FXML private TextFlow goalTextFlow;
    @FXML private Button backButton;

    @FXML
    private void backButtonPressed(final ActionEvent event) {
        super.closeAnimation(() -> ViewManagerImpl.get().popState());
    }

    @Override
    public Region getRoot() {
        return this.contents;
    }

}
