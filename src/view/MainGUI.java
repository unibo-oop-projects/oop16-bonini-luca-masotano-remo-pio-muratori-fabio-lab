package view;

import java.util.Objects;

import controller.InputHandler;
import controller.InputHandlerImpl;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import view.scene.MenuState;
import view.scene.ViewState;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    private static final int SCALE = 3;
    private static final double WIDTH = 300 * SCALE;
    private static final double HEIGHT = WIDTH * 9 / 16;

    private Stage stage;
    private ViewState state;

    private InputHandler ih = new InputHandlerImpl();

    @Override
    public void start(final Stage primaryStage) throws Exception {
        stage = primaryStage;
        stage.setTitle("Like A Bullet");
        stage.centerOnScreen();
        stage.sizeToScene();
        stage.setResizable(false);


        stage.setOnCloseRequest(e -> {
            ih.viewObserver("exit");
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
        this.stage.getScene().addEventHandler(KeyEvent.ANY, e -> state.handleKey(e));
    }

    /**
     * @return the width of the screen.
     */
    public double getWidth() {
        return WIDTH;
    }

    /**
     * @return the height of the screen.
     */
    public double getHeight() {
        return HEIGHT;
    }

    public void sendAction(String action) {
        ih.viewObserver(action);
    }

    /**
     * Send to the controller observer the key pressed.
     * @param key
     *          the key pressed.
     */
    public void addKey(final KeyCode key) {
        ih.addKey(key);
    }

    /**
     * Send to the controller observer the key released.
     * @param key
     *          the key released.
     */
    public void removeKey(final KeyCode key) {
        ih.removeKey(key);
    }
}
