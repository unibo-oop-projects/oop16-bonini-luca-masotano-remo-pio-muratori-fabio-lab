package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.scene.InGameScene;
import view.scene.InitMenuScene;
import view.scene.PauseScene;

public class MainGUI extends Application {

    private static final int SCALE = 3;
    private static final double WIDTH = 300 * SCALE;
    private static final double HEIGHT = WIDTH * 9 / 16;
    private static Stage stage;


    @Override
    public void start(final Stage stage) throws Exception {
        MainGUI.stage = stage;
        MainGUI.stage.setTitle("Like A Bullet");
        MainGUI.stage.centerOnScreen();
        MainGUI.stage.sizeToScene();
        MainGUI.stage.setResizable(false);

        MainGUI.stage.setScene(InitMenuScene.getScene());

        MainGUI.stage.show();
    }

    public static Stage getStage() {
        return stage;
    }
    public static double getWidth() {
        return WIDTH;
    }
    public static double getHeight() {
        return HEIGHT;
    }
    public static void main(String[] args) {
        launch(args);
    }
}
