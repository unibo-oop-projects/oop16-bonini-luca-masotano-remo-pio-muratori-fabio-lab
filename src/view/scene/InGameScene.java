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

/**
 * The scene used by the stage during the game.
 */
public final class InGameScene extends Scene {

    private static InGameScene igs = new InGameScene();

    private Set<KeyCode> allowedKeys = new TreeSet<>(Arrays.asList(
            KeyCode.W, KeyCode.A, KeyCode.S, KeyCode.D,
            KeyCode.UP, KeyCode.DOWN, KeyCode.LEFT, KeyCode.RIGHT,
            KeyCode.ESCAPE));

    private InGameScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());

        super.setOnKeyPressed(e-> {
            if (allowedKeys.contains(e.getCode())) {
                if (e.getCode().equals(KeyCode.ESCAPE)) {
                    MainGUI.getStage().setScene(PauseScene.getScene());
                }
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

    /**
     * Part of a SINGLETON pattern.
     * @return an initialization of this class.
     */
    public static Scene getScene() {
        return igs;
    }
}
