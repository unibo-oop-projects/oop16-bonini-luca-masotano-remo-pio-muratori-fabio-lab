package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;
import view.state.CreditsState;
import view.state.GameState;
import view.state.HelpState;
import view.state.OptionsState;

/**
 * Dedicated MenuState controller which mainly provides a first event handling for input events.
 */
public class MenuStateController implements ControllerFXML {

    @FXML private BorderPane container;
    @FXML private Button newGame;
    @FXML private Button loadGame;
    @FXML private Button optionsButton;
    @FXML private Button creditsButton;
    @FXML private Button helpButton;
    @FXML private Button exitGame;
    private MainGUI guiManager;

    @FXML
    void exitGamePressed(final ActionEvent event) {
        guiManager.sendViewEvent(new ViewEvent(EventType.BUTTON_CLICKED, "EXIT"));
    }

    @FXML
    void creditsButtonPressed(final ActionEvent event) {
        guiManager.changeState(new CreditsState(guiManager));
    }

    @FXML
    void helpButtonPressed(final ActionEvent event) {
        guiManager.changeState(new HelpState(guiManager));
    }

    @FXML
    void loadGamePressed(final ActionEvent event) {
        guiManager.changeState(new GameState(guiManager));
        guiManager.sendViewEvent(new ViewEvent(EventType.BUTTON_CLICKED, "LOAD_GAME"));
    }

    @FXML
    void newGamePressed(final ActionEvent event) {
        guiManager.changeState(new GameState(guiManager));
        guiManager.sendViewEvent(new ViewEvent(EventType.BUTTON_CLICKED, "NEW_GAME"));
    }

    @FXML
    void optionsButtonPressed(final ActionEvent event) {
        guiManager.changeState(new OptionsState(guiManager));
    }

    @FXML
    private void initialize() {
    }

    @Override
    public void initController(final MainGUI mainReference) {
        container.prefWidthProperty().bind(mainReference.getRoot().prefWidthProperty());
        container.prefHeightProperty().bind(mainReference.getRoot().prefHeightProperty());
        this.guiManager = mainReference;
        if (!guiManager.getGameRunning()) {
            this.loadGame.setDisable(true);
        }
    }

    @Override
    public Parent getRoot() {
        return container;
    }
}

