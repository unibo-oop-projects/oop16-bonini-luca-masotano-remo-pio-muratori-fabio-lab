package view;

import java.util.Objects;

import controller.ButtonObserver;
import controller.ClosureObserver;
import controller.KeyObserver;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import view.ViewEvent.EventType;
import view.state.MenuState;
import view.state.ViewState;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    private Observable subject;
    private ViewState state;
    private ViewState previousState;
    private Stage stage;
    private StackPane root;

    private static boolean gameRunning;

    @Override
    public void start(final Stage primaryStage) throws Exception {
        this.subject = new Observable();
        this.subject.addObserver(new ClosureObserver());

        GameViewImpl.get().setGUIReference(this);

        stage = primaryStage;
        stage.setTitle("Like A Bullet");
        this.root = new StackPane();
        stage.setScene(new Scene(this.root));
        this.changeState(new MenuState(this));
        //stage.setResizable(false);
        //stage.initStyle(StageStyle.UNDECORATED);
        //stage.getScene().getStylesheets().add("style.css");
        stage.centerOnScreen();
        stage.sizeToScene();
        stage.show();
        stage.setOnCloseRequest(e -> {
            this.sendViewEvent(new ViewEvent(EventType.CLOSE_REQUEST, "CLOSE_APPLICATION"));
        });
    }

    /**
     * Manage change of the scene.
     * 
     * @param newState
     *          where the new scene node tree and event listener is maintained.
     */
    public void changeState(final ViewState newState) {
        if (!Objects.isNull(this.state)) {
            this.state.getObservers().stream().forEach(e -> this.subject.removeObserver(e));
        }
        newState.getObservers().stream().forEach(e -> this.subject.addObserver(e));

        this.previousState = state;
        this.state = newState;

        this.state.modifyScene();

        this.stage.getScene().setOnKeyPressed(e -> state.handleKeyEvent(e));
        this.stage.getScene().setOnKeyReleased(e -> state.handleKeyEvent(e));
    }

    /**
     * Change the current state with the previous one.
     */
    public void previousState() {
        this.changeState(previousState);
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
    public static void setGameRunning(final boolean value) {
        gameRunning = value;
    }

    /**
     * Notify the Observable variable that an event occurred.
     * 
     * @param event
     *          the specific ViewEvent event occurred
     */
    public void sendViewEvent(final ViewEvent event) {
        subject.notifyAll(event);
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
     * Getter of the variable stage.
     * 
     * @return
     *          the stage used by the application
     */
    public Stage getStage() {
        return stage;
    }

    /**
     * Getter of the variable root.
     * @return
     *          the root node of the current scene.
     */
    public StackPane getRoot() {
        return this.root;
    }
}
