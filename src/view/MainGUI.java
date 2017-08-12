package view;

import controller.InputHandler;
import controller.InputHandlerImpl;
import javafx.application.Application;
import javafx.stage.Stage;
import view.scene.InitMenuScene;

/**
 * Used to initialize the view, providing useful methods to over view classes.
 */
public class MainGUI extends Application {

    private static final int SCALE = 3;
    private static final double WIDTH = 300 * SCALE;
    private static final double HEIGHT = WIDTH * 9 / 16;
    private static Stage stage;

    private static InputHandler ih = new InputHandlerImpl();

    @Override
    public void start(final Stage stage) throws Exception {
        MainGUI.stage = stage;
        MainGUI.stage.setTitle("Like A Bullet");
        MainGUI.stage.centerOnScreen();
        MainGUI.stage.sizeToScene();
        MainGUI.stage.setResizable(false);

        MainGUI.stage.setScene(InitMenuScene.getScene());

        MainGUI.stage.setOnCloseRequest(e -> {
            ih.viewObserver("exit");
        });
        
        MainGUI.stage.show();
    }

    /**
     * @return the stage in which is set the scene
     */
    public static Stage getStage() {
        return stage;
    }

    /**
     * @return the width of the screen.
     */
    public static double getWidth() {
        return WIDTH;
    }

    /**
     * @return the height of the screen.
     */
    public static double getHeight() {
        return HEIGHT;
    }

    /**
     * @return the input handler managed by controller.
     */
    public static InputHandler getInputHandler() {
        return ih;
    }
}
