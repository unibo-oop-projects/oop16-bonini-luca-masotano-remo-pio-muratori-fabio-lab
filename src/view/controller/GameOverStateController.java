package view.controller;

import java.util.Arrays;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import view.MainGUI;
import view.state.MenuState;

public class GameOverStateController extends AbstractControllerFXML {

    @FXML private FlowPane gameOverRoot;
    @FXML private Button exitButton;

    @FXML
    void exitButtonPressed(final ActionEvent event) {
        MainGUI.get().pushState(new MenuState());
    }

    @Override
    public Region getRoot() {
        return gameOverRoot;
    }
    
    void initialize() {
    }
}
