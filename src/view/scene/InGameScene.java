package view.scene;

import java.util.Set;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import model.Entity;
import model.HitboxCircle;
import model.MovableEntity;
import view.MainGUI;

/**
 * The scene used by the stage during the game.
 */
public final class InGameScene extends Scene {

    private static InGameScene igs = new InGameScene();
    private static Canvas c;

    private InGameScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());

        new InGameEventHandler(this);
    }

    private static Parent getParent() {
        Pane root = new Pane();

        c = new Canvas(MainGUI.getWidth(), MainGUI.getHeight());
        GraphicsContext gc = c.getGraphicsContext2D();
        gc.setFill(Color.BISQUE);
        gc.fillRect(0, 0, MainGUI.getWidth(), MainGUI.getHeight());
        gc.setFill(Color.RED);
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
     * @param staticObjects
     *          a set of object that will be rendered
     * @param dynamicObjects
     *          a set of objects that will be rendered
     */
    public void draw(final Set<MovableEntity<HitboxCircle>> staticObjects, final Set<MovableEntity<HitboxCircle>> dynamicObjects) {

        GraphicsContext gc = c.getGraphicsContext2D();

        gc.setFill(Color.AQUA);
        gc.fillRect(0, 0, c.getWidth(), c.getHeight());

        gc.setFill(Color.RED);
        double scale = MainGUI.getWidth() / 1600;
        for (MovableEntity<HitboxCircle> elem : staticObjects) {
           /* double centerX = elem.getX() - elem.getHitbox().getRadius();
            double centerY = elem.getY() - elem.getHitbox().getRadius();*/
            gc.fillOval(elem.getX() * scale, c.getHeight() - elem.getY() * scale, elem.getHitbox().getRadius() * scale , elem.getHitbox().getRadius()* scale);
        }
        for (MovableEntity<HitboxCircle> elem : dynamicObjects) {
            //gc.fillRect(arg0, arg1, arg2, arg3);
        }
    }
}
