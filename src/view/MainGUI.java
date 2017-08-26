package view;

import java.util.Objects;

import controller.Input;
import controller.InputHandler;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import util.Pair;
import view.scene.MenuState;
import view.scene.ViewState;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {
    private static InputHandler ih;
    private ViewState state;
    private Stage stage;

    private boolean gameRunning;

    @Override
    public void start(final Stage primaryStage) throws Exception {

        GameViewImpl.get().setGUIReference(this);

        stage = primaryStage;
        stage.setTitle("Like A Bullet");
        stage.centerOnScreen();
        stage.sizeToScene();
        //stage.setResizable(false);
        //stage.initStyle(StageStyle.UNDECORATED);

        this.changeState(new MenuState(this));

        stage.show();

        stage.setOnCloseRequest(e -> {
            Platform.runLater(() -> ih.viewObserver(Input.EXIT));
        });
    }

    /**
     * Manage  change of the scene.
     * 
     * @param state
     *          where the new scene node tree and event listener is maintained.
     */
    public void changeState(final ViewState state) {
        this.state = state;

        this.modifyParent();
        this.setEventsListener();
    }

    private void modifyParent() {
        if (Objects.isNull(stage.getScene())) {
            Scene scene = new Scene(state.getRoot());
            scene.getStylesheets().add("style.css");
            stage.setScene(scene);
        } else {
            this.stage.getScene().setRoot(state.getRoot());
        }
    }

    private void setEventsListener() {
        this.stage.getScene().setOnKeyPressed(e -> state.handleKeyPress(e));
        this.stage.getScene().setOnKeyReleased(e -> state.handleKeyRelease(e));
    }

    /**
     * Send a controller action to the observer.
     * 
     * @param action
     *          the action to manage in the controller.
     */
    public void sendAction(final Input action) {
        ih.viewObserver(action);
    }

    /**
     * Send to the controller observer the key pressed.
     * 
     * @param key
     *          the key pressed.
     */
    public void addKey(final KeyCode key) {
        ih.addKey(key);
    }

    /**
     * Send to the controller observer the key released.
     * 
     * @param key
     *          the key released.
     */
    public void removeKey(final KeyCode key) {
        ih.removeKey(key);
    }

    /**
     * Set the view to controller observer.
     * 
     * @param observer
     *          an initialization of the observer
     */
    public static void setObserver(final InputHandler observer) {
        ih = observer;
    }

    /**
     * Used to receive calls from GameView to manage specific events of the game like "game over" or "room change".
     * 
     * @param string
     *          the specific event identifier
     */
    public void receiveGameEvent(final String string) {
        this.state.handleGameEvent(string);
    }

    /**
     * Getter of gameRunning.
     * 
     * @return
     *          true if there's a game "on hold"
     */
    public boolean getGameRunning() {
        return gameRunning;
    }

    /**
     * Setter of gameRunning.
     * 
     * @param value
     *          the value to set
     */
    public void setGameRunning(final boolean value) {
        gameRunning = value;
    }
}
