package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;

public class PauseScene {
    private static PauseScene p = new PauseScene();

    public static PauseScene getPauseScene() {
        return p;
    }

    public Scene getScene(MainGUI mainGUI) {
        
        AnchorPane ap = new AnchorPane();
        ap.setPrefSize(mainGUI.getWidth(), mainGUI.getHeight());
        Label p = new Label("Pause");
        p.setPrefSize(mainGUI.getWidth(), mainGUI.getHeight());
        p.setAlignment(Pos.CENTER);
        ap.getChildren().add(p);
        
         Scene s = new Scene(ap);

         s.setOnKeyPressed(e-> {
             if (e.getCode() .equals(KeyCode.P)) {
                 mainGUI.setGuiState(ViewGUIStates.inGame);
                 
             }
         });
         return s;
    }
}
