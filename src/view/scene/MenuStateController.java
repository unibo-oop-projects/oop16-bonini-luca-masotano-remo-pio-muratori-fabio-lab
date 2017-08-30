package view.scene;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * Dedicated MenuState controller which mainly provides a first event handling for input events.
 */
public class MenuStateController {

    @FXML
    private BorderPane rootContainer;

    @FXML
    private VBox centerContainer;

    @FXML
    private Button newGame;

    @FXML
    private Button loadGame;

    @FXML
    private Button continueGame;

    @FXML
    private BorderPane lowerContainer;

    @FXML
    private HBox lowerRightContainer;

    @FXML
    private Button optionsButton;

    @FXML
    private Button creditsButton;

    @FXML
    private Button helpButton;

    @FXML
    private Button exitGame;

    private MainGUI guiManager;

    @FXML
    void continueGamePressed(final ActionEvent event) {
        if (guiManager.getGameRunning()) {
            guiManager.changeState(new GameState(guiManager));
            guiManager.sendEvent(new ViewEvent(EventType.BUTTON_CLICKED, "RESUME"));
        } else {
            System.out.println("No game to continue");
        }
    }

    @FXML
    void exitGamePressed(final ActionEvent event) {
        guiManager.sendEvent(new ViewEvent(EventType.BUTTON_CLICKED, "EXIT"));
    }

    @FXML
    void creditsButtonPressed(final ActionEvent event) {

    }

    @FXML
    void helpButtonPressed(final ActionEvent event) {

    }

    @FXML
    void keyPressed(final KeyEvent event) {

    }

    @FXML
    void keyReleased(final KeyEvent event) {

    }

    @FXML
    void loadGamePressed(final ActionEvent event) {
        guiManager.changeState(new GameState(guiManager));
        guiManager.sendEvent(new ViewEvent(EventType.BUTTON_CLICKED, "LOAD_GAME"));
    }

    @FXML
    void newGamePressed(final ActionEvent event) {
        guiManager.changeState(new GameState(guiManager));
        guiManager.sendEvent(new ViewEvent(EventType.BUTTON_CLICKED, "NEW_GAME"));
    }

    @FXML
    void optionsButtonPressed(final ActionEvent event) {

    }

    /**
     * Set the MainGUI reference needed by other methods.
     * 
     * @param manager
     *          the initialized MainGUI class
     */
    public void initData(final MainGUI manager) {
        this.guiManager = manager;
    }

}

