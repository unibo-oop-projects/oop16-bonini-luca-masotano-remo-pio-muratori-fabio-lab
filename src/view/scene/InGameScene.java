package view.scene;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import view.MainGUI;

public class InGameScene extends Scene{


    private static InGameScene igs = new InGameScene();

    private Set<KeyCode> allowedKeys = new TreeSet<>(Arrays.asList(
            KeyCode.W, KeyCode.A, KeyCode.S, KeyCode.D,
            KeyCode.UP,KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT,
            KeyCode.ESCAPE));
    
    private InGameScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());

        super.setOnKeyPressed(e-> {
            if (allowedKeys.contains(e.getCode())) {
                if (e.getCode().equals(KeyCode.ESCAPE)) {
                    MainGUI.getStage().setScene(PauseScene.getScene());
                }
                //avvisare observer controller
            }            
        });
    }

    private static Parent getParent() {
        Pane root = new Pane();
        
        Canvas c = new Canvas(MainGUI.getWidth(), MainGUI.getHeight());
        GraphicsContext gc = c.getGraphicsContext2D();
        gc.setFill(Color.BISQUE);
        gc.fillRect(0, 0, MainGUI.getWidth(), MainGUI.getHeight());
        root.getChildren().add(c);
        
        return root;
    }

    public static Scene getScene() {
        return igs;
    }
}
