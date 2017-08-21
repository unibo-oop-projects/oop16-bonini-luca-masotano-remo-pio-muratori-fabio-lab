package view.scene;

import controller.Input;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import view.MainGUI;
import view.render.CanvasDrawerImpl;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private Pane root;
    private MainGUI manager;
    private CanvasDrawerImpl drawer;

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

        this.drawer = CanvasDrawerImpl.getSingleton();
        this.drawer.setCanvas(c);
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleKeyRelease(final KeyEvent e) {
        if (e.getCode().equals(KeyCode.ESCAPE)) {
            manager.sendAction(Input.STOP);
            manager.changeState(new PauseState(manager));
        }
        manager.removeKey(e.getCode());
    }

    @Override
    public void handleKeyPress(final KeyEvent e) {
        manager.addKey(e.getCode());
    }
}