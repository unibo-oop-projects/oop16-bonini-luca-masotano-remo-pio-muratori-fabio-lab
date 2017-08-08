package view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;

public class InGameScene {


    private static InGameScene igs = new InGameScene();
 
    private InGameScene() {}
    
    public static InGameScene getInGameScene() {
        return igs;
    }
  
    
    public Scene getScene(MainGUI gui ) {
        StackPane root = new StackPane();

        Canvas c = new Canvas(gui.getWidth(), gui.getHeight());

        GraphicsContext gc = c.getGraphicsContext2D();

        gc.setFill(Color.BISQUE);
        gc.fillRect(0, 0, gui.getWidth(), gui.getHeight());

        gc.setFill(Color.RED);
        gc.fillRect(0, 0, 100, 100);

        root.getChildren().add(c);
        BorderPane bp = new BorderPane();

        Button b = new Button("Exit game");
        b.setPrefHeight(60);
        b.setPrefWidth(100);
        b.setTranslateX(gui.getWidth() - b.getPrefWidth());
        b.setAlignment(Pos.BASELINE_CENTER);
        
        b.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                gui.setGuiState(ViewGUIStates.initMenu);
                System.out.println("back to initMenu");
            }
        });
        
        bp.setBottom(b);

        root.getChildren().add(bp);

        Scene sc = new Scene(root);
        
        sc.setOnKeyPressed(e-> {
            if (e.getCode() == KeyCode.P) {
                gui.setGuiState(ViewGUIStates.pauseMenu);
                //comunicare anche al controller la pressione di p
            }
            if (e.getCode() == KeyCode.W) {
                System.out.println("W");
            }

            if (e.getCode() == KeyCode.A) {
                System.out.println("A");
            }
            if (e.getCode() == KeyCode.S) {
                System.out.println("S");
            }
            if (e.getCode() == KeyCode.D) {
                System.out.println("D");
            }
        });
        
        return sc;
    }
    
    
}
