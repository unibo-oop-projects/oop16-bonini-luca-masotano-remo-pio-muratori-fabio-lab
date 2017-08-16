package view.scene;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.Pane;
import view.MainGUI;
import view.render.CanvasDrawer;

/**
 * The scene used by the stage during the game.
 */
public final class InGameScene extends Scene {

    /**
     * Constructor of the scene.
     * Here is also initialized the event handler to catch key events.
     */
    public InGameScene() {

        super(getParent(), MainGUI.get().getWidth(), MainGUI.get().getHeight());

        new InGameEventHandler(this);
    }

    private static Parent getParent() {
        Pane root = new Pane();

        Canvas c = new Canvas(MainGUI.get().getWidth(), MainGUI.get().getHeight());

        root.getChildren().add(c);

        new CanvasDrawer(c);

        return root;
    }
}
