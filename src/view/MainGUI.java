package view;

import java.util.Objects;
import java.util.Optional;
import java.util.Stack;

import controller.ClosureObserver;
import controller.event.Event;
import controller.event.StandardEvent;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import view.ViewEvent.EventType;
import view.state.GameOverState;
import view.state.MenuState;
import view.state.ViewState;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    private Observable subject;
    private Stage stage;
    private Stack<ViewState> stateStack = new Stack<>();
    private static boolean gameRunning;
    private static MainGUI singleton;

    @Override
    public void start(final Stage stage) throws Exception {
        singleton = this;

        this.stage = stage;

        this.subject = new Observable();
        this.subject.addObserver(new ClosureObserver());

        SceneManager.get().init(stage);

        this.pushState(new MenuState());

        stage.show();
        stage.setOnCloseRequest(e -> {
            this.sendViewEvent(new StandardEvent("CLOSE_REQUEST"));
        });
    }

    /**
     * Manage the change of the current state as well as the scene contents.
     * 
     * @param newState
     *          the ViewState object to use as a strategy to modify scene, provide observers, handle key events
     */
    public void pushState(final ViewState newState) {
        if (!this.stateStack.isEmpty()) {
            this.stateStack.lastElement().getObservers().stream().forEach(e -> this.subject.removeObserver(e));
        }
        newState.getObservers().stream().forEach(e -> this.subject.addObserver(e));

        this.stateStack.push(newState);

        this.stateStack.lastElement().modifyScene(SceneManager.get());

        this.stage.getScene().setOnKeyPressed(e -> {
            stateStack.lastElement().handleKeyEvent(e);
        });
        this.stage.getScene().setOnKeyReleased(e -> {
            stateStack.lastElement().handleKeyEvent(e);
        });
    }

    public void popState() {
        if (!this.stateStack.isEmpty()) {
            this.stateStack.lastElement().getObservers().stream().forEach(e -> this.subject.removeObserver(e));
        }

        this.stateStack.pop();

        this.stateStack.lastElement().getObservers().stream().forEach(e -> this.subject.addObserver(e));

        this.stage.getScene().setOnKeyPressed(e -> {
            stateStack.lastElement().handleKeyEvent(e);
        });
        this.stage.getScene().setOnKeyReleased(e -> {
            stateStack.lastElement().handleKeyEvent(e);
        });

        SceneManager.get().popLayer();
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
    public void sendViewEvent(final Event event) {
        subject.notifyAll(event);
    }

    /**
     * Used to receive calls from GameView to manage specific events of the game like "game over" or "room change".
     * 
     * @param string
     *          the specific event identifier
     */
    public void receiveGameEvent(final String string) {
        if (string.equals("go")) {
            Platform.runLater(() -> this.pushState(new GameOverState()));
        }
    }

    public static void initMainGUI(Optional<String[]> args) {
        launch();
    }

    public static MainGUI get() {
        if (Objects.isNull(singleton)) {
            throw new IllegalStateException("Class not initialized");
        }
        return singleton;
    }
}
