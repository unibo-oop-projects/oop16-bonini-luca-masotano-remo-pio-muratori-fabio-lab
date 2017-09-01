package view;

import java.util.Objects;

import controller.ButtonObserver;
import controller.ClosureObserver;
import controller.KeyObserver;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.ViewEvent.EventType;
import view.scene.MenuState;
import view.scene.ViewState;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    private Observable subject;
    private ViewState state;
    private Stage stage;

    private static boolean gameRunning;

    @Override
    public void start(final Stage primaryStage) throws Exception {
        this.initializeObservable();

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
            this.sendViewEvent(new ViewEvent(EventType.CLOSE_REQUEST, "CLOSE_APPLICATION"));
        });
    }

    private void initializeObservable() {
        this.subject = new Observable();
        this.subject.addObserver(new KeyObserver());
        this.subject.addObserver(new ButtonObserver());
        this.subject.addObserver(new ClosureObserver());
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
}
