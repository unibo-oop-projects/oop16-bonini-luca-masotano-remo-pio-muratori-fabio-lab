package view;

import java.util.Set;

import controller.InputHandler;
import controller.InputHandlerImpl;
import javafx.application.Application;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import view.scene.InitMenuScene;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    private static MainGUI singleton = new MainGUI();

    private static final int SCALE = 3;
    private static final double WIDTH = 300 * SCALE;
    private static final double HEIGHT = WIDTH * 9 / 16;

    private static Stage stage;
    //private GameViewState state;

    private static InputHandler ih = new InputHandlerImpl();

    @Override
    public void start(final Stage primaryStage) throws Exception {
        stage = primaryStage;
        stage.setTitle("Like A Bullet");
        stage.centerOnScreen();
        stage.sizeToScene();
        stage.setResizable(false);

        stage.setScene(new InitMenuScene());

        stage.setOnCloseRequest(e -> {
            ih.viewObserver("exit");
        });

        stage.show();
    }

    /**
     * @return the stage in which is set the scene
     */
    public Stage getStage() {
        return stage;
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
    
    public void addKey(KeyCode key) {
        ih.addKey(key);
    }
    
    public void removeKey(KeyCode key) {
        ih.removeKey(key);
    }
    
    public static MainGUI get() {
        return singleton;
    }
}
