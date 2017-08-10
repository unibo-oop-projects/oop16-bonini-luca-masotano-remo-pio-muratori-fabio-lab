package view.scene;

import java.util.Set;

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

    private static Canvas c = new Canvas(MainGUI.getWidth(), MainGUI.getHeight());
    private static GraphicsContext gc = c.getGraphicsContext2D();

    private InGameScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());

        super.setOnKeyPressed(e-> {
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                MainGUI.getStage().setScene(PauseScene.getScene());
            }
        });

        new InGameEventHandler(this);
    }

    private static Parent getParent() {
        Pane root = new Pane();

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

    /**
     * Method used to draw elements on a canvas;
     * called ideally at least 1 time per game loop.
     * 
     * @param a
     *          a set of object that will be rendered
     * @param b
     *          a set of objects that will be rendered
     */
    public void draw(final Set<Object> a, final Set<Object> b) {
        System.out.println(a + " " + b);
        for (Object elem : a) {
            //gc.fillRect(arg0, arg1, arg2, arg3);
        }
        for (Object elem : b) {
            //gc.fillRect(arg0, arg1, arg2, arg3);
        }
    }
}
