package view.controller;

import java.util.Arrays;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import util.SceneControllerLoaderProxy.FxmlID;
import view.ViewManagerImpl;
import view.state.GameState;
import view.state.WindowState;

/**
 * Controller of the MenuScreen FXML file.
 */
public class MenuSceneControllerImpl extends AbstractControllerFXML implements MenuSceneController {

    @FXML private BorderPane container;
    @FXML private Button newGame;
    @FXML private Button loadGame;
    @FXML private Button optionsButton;
    @FXML private Button creditsButton;
    @FXML private Button helpButton;
    @FXML private Button exitGame;

    @FXML
    private void creditsButtonPressed(final ActionEvent event) {
        ViewManagerImpl.get().pushState(new WindowState(FxmlID.CREDITS));
    }

    @FXML
    private void helpButtonPressed(final ActionEvent event) {
        ViewManagerImpl.get().pushState(new WindowState(FxmlID.HELP));
    }

    @FXML
    private void loadGamePressed(final ActionEvent event) {
        ViewManagerImpl.get().pushState(new GameState());
    }

    @FXML
    private void newGamePressed(final ActionEvent event) {
        ViewManagerImpl.get().pushState(new GameState());
    }

    @FXML
    private void optionsButtonPressed(final ActionEvent event) {
        ViewManagerImpl.get().pushState(new WindowState(FxmlID.OPTIONS));
    }

    @FXML
    private void initialize() {
        super.setButtonNotification(
                Arrays.asList(newGame, loadGame, optionsButton, creditsButton, helpButton, exitGame), "MENU");
    }

    @Override
    public Region getRoot() {
        return container;
    }

    @Override
    public void checkLoadButton() {
        this.loadGame.setDisable(!ViewManagerImpl.get().isGameRunning());
    }
}
