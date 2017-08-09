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
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import view.MainGUI;

public class PauseScene extends Scene {
    private static PauseScene ps = new PauseScene();

    private PauseScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());


        super.setOnKeyPressed(e-> {

            if (e.getCode() == KeyCode.ESCAPE) {
                MainGUI.getStage().setScene(InGameScene.getScene());
            }
        });
    }

    private static Parent getParent(){
        VBox hb = new VBox();

        Button main = new Button("Main menu");

        hb.getChildren().add(main);
        main.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                //aggiornare controller
                MainGUI.getStage().setScene(InitMenuScene.getScene());
            }
        });

        hb.setAlignment(Pos.CENTER);

        BorderPane bp = new BorderPane();
        bp.setCenter(hb);
        return bp;
    }

    public static Scene getScene() {
        return ps;
    }
}