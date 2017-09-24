package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import view.ViewManagerImpl;
import view.state.MenuState;

/**
 * Controller of the GameOverScreen FXML file.
 */
public class GameOverSceneController extends AbstractControllerFXML {

    @FXML private BorderPane contents;
    @FXML private Button exitButton;

    @FXML
    private void exitButtonPressed(final ActionEvent event) {
        super.closeAnimation(() -> ViewManagerImpl.get().pushState(new MenuState()));
    }

    @Override
    public Region getRoot() {
        return this.contents;
    }
}
