package view;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainGUI extends Application {

    private static final int SCALE = 3;
    private static final int WIDTH = 300 * SCALE;
    private static final int HEIGHT = WIDTH * 9 / 16;

    private ViewGUIStates state = ViewGUIStates.initMenu;
    private Stage stage;
    
    public void start(Stage stage) throws Exception {
        this.stage = stage;
        
        modifyScene();
        
        stage.setResizable(false);
        stage.sizeToScene();
        stage.show();
    }
    private void modifyScene() {
        Scene s = null;
        switch (state) {
        case initMenu:
            s = InitMenuScene.getInitMenuScene().getScene(this);
            break;
        case inGame:
            s = InGameScene.getInGameScene().getScene(this);
            break;
        case pauseMenu:
            s = PauseScene.getPauseScene().getScene(this);
            break;
        default:
            s = InitMenuScene.getInitMenuScene().getScene(this);
            break;
        }
        stage.setScene(s);
    }

    public static void main(String[] args) {
        launch(args);
    }

    public void setGuiState(ViewGUIStates state) {
        this.state = state;
        this.modifyScene();
    }

    public double getWidth() {
        return WIDTH;
    }
    public double getHeight() {
        return HEIGHT;
    }

}
