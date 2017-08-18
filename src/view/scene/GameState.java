package view.scene;

import java.util.Random;

import javafx.animation.AnimationTimer;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import view.MainGUI;
import view.render.CanvasDrawer;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private Pane root;
    private MainGUI manager;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public GameState(final MainGUI manager) {
        this.manager = manager;
        this.root = new Pane();

        Canvas c = new Canvas(manager.getWidth(), manager.getHeight());

        root.getChildren().add(c);

        new CanvasDrawer(c);
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleKey(final KeyEvent e) {
        
        
        final long startNanoTime = System.nanoTime();
        Random r = new Random();
        new AnimationTimer()
        {
            public void handle(long currentNanoTime)
            {
                
                
                if (e.getCode().equals(KeyCode.P) && e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
                    manager.sendAction("stop");
                    manager.changeState(new PauseState(manager));
                } else {
                    if (e.getEventType().equals(KeyEvent.KEY_PRESSED)) {
                        manager.addKey(e.getCode());
                    } else {
                        manager.removeKey(e.getCode());
                    }
                }
            }
        }.start();
        
        
    }
}
