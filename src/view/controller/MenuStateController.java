package view.controller;

import controller.event.ButtonEventImpl;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import view.MainGUI;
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

    @FXML
    void exitGamePressed(final ActionEvent event) {
        MainGUI.get().sendViewEvent(new ButtonEventImpl(exitGame.getText(), "MENU"));
    }

    @FXML
    void creditsButtonPressed(final ActionEvent event) {
        MainGUI.get().pushState(new CreditsState());
    }

    @FXML
    void helpButtonPressed(final ActionEvent event) {
        MainGUI.get().pushState(new HelpState());
    }

    @FXML
    void loadGamePressed(final ActionEvent event) {
        MainGUI.get().pushState(new GameState());
        MainGUI.get().sendViewEvent(new ButtonEventImpl(loadGame.getText().toLowerCase(), "MENU"));
    }

    @FXML
    void newGamePressed(final ActionEvent event) {
        MainGUI.get().pushState(new GameState());
        MainGUI.get().sendViewEvent(new ButtonEventImpl(newGame.getText(), "MENU"));
    }

    @FXML
    void optionsButtonPressed(final ActionEvent event) {
        MainGUI.get().pushState(new OptionsState());
    }

    @FXML
    void initialize() {
        this.loadGame.setDisable(!MainGUI.get().getGameRunning());
    }

    @Override
    public Region getRoot() {
        return container;
    }
}

