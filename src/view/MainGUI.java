package view;

import java.util.Objects;
import java.util.Optional;
import java.util.Stack;

import controller.ClosureObserver;
import controller.event.Event;
import controller.event.StandardEvent;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import util.ProxySceneControllerLoader.FxmlID;
import view.state.MenuState;
import view.state.ViewState;
import view.state.WindowState;

/**
 * Class used to initialize the javafx thread and provides usefull methods to
 * manage both the scene graph contents and comunications with
 * {@link controller.Observer}; this is achieved by using the state pattern.
 * 
 * Moreover, states are changed using a stack policy; the current state is
 * always the top one.
 */
public class MainGUI extends Application {

    private Stage stage;
    private Stack<ViewState> stateStack = new Stack<>();
    private ObserverManager subject;
    private SceneManager sceneManager;
    private static boolean gameRunning;
    private static MainGUI singleton;

    @Override
    public void start(final Stage stage) throws Exception {
        setSingleton(this);

        this.stage = stage;

        this.subject = new ObserverManager();
        this.subject.addObserver(new ClosureObserver());

        sceneManager = new SceneManager(stage);

        this.pushState(new MenuState());

        stage.show();
        stage.setOnCloseRequest(e -> {
            this.sendViewEvent(new StandardEvent("CLOSE_REQUEST"));
        });

        // disabled annoying space autoclick to resolve bug.
        stage.addEventFilter(KeyEvent.ANY, k -> {
            if (k.getCode().equals(KeyCode.SPACE)) {
                k.consume();
            }
        });
    }

    /**
     * Manage the change of the current state as well as the scene contents; the new
     * state knows how the state stack and the scene graph must be changes.
     * 
     * @param newState
     *            the ViewState object to use as a strategy to modify scene, provide
     *            observers, handle key events
     */
    public void pushState(final ViewState newState) {
        this.updateCurrentState(
                this.stateStack.isEmpty() ? Optional.empty() : Optional.of(this.stateStack.lastElement()),
                Optional.of(newState));

        newState.modifyStateStack(this.stateStack);
        this.stateStack.lastElement().modifyScene(this.sceneManager);
    }

    /**
     * Remove the state at the top of the states stack, adapting both the scene
     * contents and the current state references.
     */
    public void popState() {
        if (this.stateStack.isEmpty()) {
            throw new IllegalStateException();
        }

        this.updateCurrentState(Optional.of(this.stateStack.lastElement()),
                this.stateStack.size() == 1 ? Optional.empty() : Optional.of(stateStack.get(stateStack.size() - 2)));

        this.stateStack.pop();
        this.sceneManager.popLayer();
    }

    /**
     * Notify the Observable variable that an event occurred.
     * 
     * @param event
     *            the specific ViewEvent event occurred
     */
    public void sendViewEvent(final Event event) {
        subject.notifyAll(event);
    }

    /**
     * Used to receive calls from GameView to manage specific events of the game
     * like "game over" or "room change".
     * 
     * @param string
     *            the specific event identifier
     */
    public void receiveGameEvent(final String string) {
        if (string.equals("go")) {
            Platform.runLater(() -> this.pushState(new WindowState(FxmlID.GAME_OVER)));
        }
    }

    /**
     * Resize the scene by setting the scale property.
     */
    public void resizeScene() {
        this.sceneManager.scaleRootContents();
    }

    /**
     * Getter of the variable gameRunning.
     * 
     * @return true if there's a game "on hold" false otherwise
     */
    public boolean getGameRunning() {
        return gameRunning;
    }

    private void updateCurrentState(final Optional<ViewState> oldState, final Optional<ViewState> newState) {
        if (oldState.isPresent()) {
            oldState.get().getObservers().stream().forEach(e -> this.subject.removeObserver(e));
            this.stage.getScene().removeEventHandler(KeyEvent.ANY, oldState.get().getKeyEventHandler());
        }
        if (newState.isPresent()) {
            newState.get().getObservers().stream().forEach(e -> this.subject.addObserver(e));
            this.stage.getScene().addEventHandler(KeyEvent.ANY, newState.get().getKeyEventHandler());
        }
    }

    /**
     * Starts the javafx main class.
     * 
     * @param args
     *            the optional args passed at the lauch of the application
     */
    public static void initMainGUI(final Optional<String[]> args) {
        launch();
    }

    /**
     * Getter of the singleton of this class; if the javafx thread is not already
     * lauched a IllegalStateException is thrown.
     *
     * @return an istance of MainGUI
     */
    public static MainGUI get() {
        if (Objects.isNull(singleton)) {
            throw new IllegalStateException("Class not initialized");
        }
        return singleton;
    }

    /**
     * Setter of gameRunning.
     * 
     * @param value
     *            the value to set
     */
    public static void setGameRunning(final boolean value) {
        gameRunning = value;
    }

    private static void setSingleton(final MainGUI value) {
        singleton = value;
    }
}
