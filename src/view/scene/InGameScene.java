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
import view.render.CanvasDrawer;

/**
 * The scene used by the stage during the game.
 */
public final class InGameScene extends Scene {
    private static CanvasDrawer cd;
    
    public InGameScene() {
        
        super(getParent(), MainGUI.get().getWidth(), MainGUI.get().getHeight());

        new InGameEventHandler(this);
    }

    private static Parent getParent() {
        Pane root = new Pane();

        Canvas c = new Canvas(MainGUI.get().getWidth(), MainGUI.get().getHeight());

        root.getChildren().add(c);

        cd = new CanvasDrawer(c);
        new Thread(cd).start();

        return root;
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
    public void draw(final Set<MovableEntity> staticObjects, final Set<MovableEntity> dynamicObjects) {

    }
    
    public static void stopRendering() {
        System.out.println("asasdasdads");
        cd.stopRendering();
    }
}
