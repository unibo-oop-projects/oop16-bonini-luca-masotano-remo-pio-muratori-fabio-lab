package view;

import java.util.Objects;

import controller.Input;
import controller.InputHandler;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import view.scene.MenuState;
import view.scene.ViewState;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    /*
    private static final int SCALE = 3;
    private static final double WIDTH = 300 * SCALE;
    private static final double HEIGHT = WIDTH * 9 / 16;
     */
    private static final double WIDTH = 800;
    private static final double HEIGHT = 450;


    private Stage stage;
    private ViewState state;

    private static InputHandler ih;

    private boolean gameRunning;

    @Override
    public void start(final Stage primaryStage) throws Exception {

        GameViewImpl.get().setGUIReference(this);

        stage = primaryStage;
        stage.setTitle("Like A Bullet");
        stage.centerOnScreen();
        stage.sizeToScene();
        stage.setResizable(false);
        //stage.initStyle(StageStyle.UNDECORATED);
        stage.setOnCloseRequest(e -> {
            Platform.runLater(() -> ih.viewObserver(Input.EXIT));
        });

        this.changeState(new MenuState(this));

        stage.show();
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
     * Getter of the preferred width of the screen.
     * 
     * @return the width of the screen.
     */
    public double getWidth() {
        return WIDTH;
    }

    /**
     * Getter of the preferred height of the screen.
     * 
     * @return the height of the screen.
     */
    public double getHeight() {
        return HEIGHT;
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

    public void setGameState(String string) {

        if (string.equals("gameover")) {
            gameRunning = false;
            changeState(new MenuState(this));
        } else if (string.equals("started")) {
            gameRunning = true;
        }

    }

    public boolean getGameState() {
        return gameRunning;
    }
}
