package view;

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
    private int fpsSelected;

    private static boolean gameRunning;

    @Override
    public void start(final Stage primaryStage) throws Exception {
        this.initializeObservable();

        GameViewImpl.get().setGUIReference(this);

        stage = primaryStage;
        stage.setTitle("Like A Bullet");
        stage.centerOnScreen();
        stage.sizeToScene();
        stage.setResizable(false);
        //stage.initStyle(StageStyle.UNDECORATED);

        this.root = new StackPane();
        stage.setScene(new Scene(this.root));
        //stage.getScene().getStylesheets().add("style.css");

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
     * Manage change of the scene.
     * 
     * @param newState
     *          where the new scene node tree and event listener is maintained.
     */
    public void changeState(final ViewState newState) {
        this.previousState = state;
        this.state = newState;

        this.state.modifySceneTree();

        this.stage.getScene().setOnKeyPressed(e -> state.handleKeyEvent(e));
        this.stage.getScene().setOnKeyReleased(e -> state.handleKeyEvent(e));
    }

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

    public int getFPSSelected() {
        return fpsSelected;
    }

    public void setFPSSelected(int value) {
        this.fpsSelected = value;
    }
}
