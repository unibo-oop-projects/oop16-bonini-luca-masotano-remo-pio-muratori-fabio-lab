package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import view.MainGUI;
import view.state.MenuState;

public class HelpStateController implements ControllerFXML{

    @FXML
    private FlowPane helpRoot;

    @FXML
    private BorderPane contents;

    @FXML
    private TextFlow movementTextFlow;

    @FXML
    private TextFlow shootingTextFlow;

    @FXML
    private TextFlow goalTextFlow;

    @FXML
    private Button backButton;

    private MainGUI manager;

    @FXML
    void backButtonPressed(final ActionEvent event) {
        this.manager.changeState(new MenuState(manager));
    }

    @FXML
    private void initialize() {
        Text movementsTitle = new Text();
        movementsTitle.setText("How to move?\n\n");
        Text movementsContents = new Text();
        movementsContents.setText("Use W, A, S, D to move in the room. Dodge enemies attacks to survive, you are not immortal.");
        movementTextFlow.getChildren().addAll(movementsTitle, movementsContents);

        Text shootsTitle = new Text();
        shootsTitle.setText("How to survive?\n\n");
        Text shootsContents = new Text();
        shootsContents.setText("Use ARROW KEYS to attack enemies. Kill each enemy you meet to advance in your adventure.");
        shootingTextFlow.getChildren().addAll(shootsTitle, shootsContents);

        Text goalTitle = new Text();
        goalTitle.setText("How to win?\n\n");
        Text goalContents = new Text();
        goalContents .setText("Explore the dungeon, find useful objects and then kill the dungeon boss.\nEasy, isn't it?");
        goalTextFlow.getChildren().addAll(goalTitle, goalContents);
    }

    @Override
    public void initController(final MainGUI mainReference) {
        this.manager = mainReference;
    }

    @Override
    public Region getRoot() {
        return helpRoot;
    }

}
