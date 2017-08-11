package view.scene;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import view.MainGUI;

/**
 * The scene used by the stage when the game is stopped.
 */
public final class PauseScene extends Scene {
    private static PauseScene ps = new PauseScene();

    private PauseScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());

        this.getStylesheets().add("style.css");
        super.setOnKeyPressed(e-> {

            if (e.getCode() == KeyCode.ESCAPE) {
                MainGUI.getStage().setScene(InGameScene.getScene());
                MainGUI.getInputHandler().viewObserver("start");
            }
        });
    }

    private static Parent getParent() {
        VBox hb = new VBox();

        Label title = new Label("Like a BULLET");

        Label pauseText = new Label("Pause");
        pauseText.setId("sottoTitle");
        Button main = new Button("Main menu");
        hb.getChildren().addAll(title, pauseText, main);

        main.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(final ActionEvent e) {
                MainGUI.getInputHandler().viewObserver("stop");
                MainGUI.getStage().setScene(InitMenuScene.getScene());
            }
        });

        hb.setAlignment(Pos.CENTER);

        BorderPane bp = new BorderPane();
        bp.setCenter(hb);
        return bp;
    }

    /**
     * Part of a SINGLETON pattern.
     * @return an initialization of this class.
     */
    public static Scene getScene() {
        return ps;
    }
}