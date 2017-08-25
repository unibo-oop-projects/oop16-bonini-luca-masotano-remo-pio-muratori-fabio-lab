package view.scene;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import com.sun.media.sound.SimpleInstrument;

import controller.Input;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import view.MainGUI;
import view.render.CanvasDrawerImpl;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private Parent root;
    private MainGUI manager;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public GameState(final MainGUI manager) {

        this.manager = manager;
        this.manager.setGameRunning(true);

        final FXMLLoader loader = new FXMLLoader();
        final String fxmlDocPath = "res/view/game/gameFXML.fxml";
        FileInputStream fxmlStream = null;
        try {
            fxmlStream = new FileInputStream(fxmlDocPath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        try {
            this.root = (AnchorPane) loader.load(fxmlStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        final GameStateController controller = 
                loader.<GameStateController>getController();
        controller.initData(manager);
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

    @Override
    public void handleGameEvent(final String string) {
        if (string.equals("go")) {
            manager.setGameRunning(false);
            manager.changeState(new MenuState(manager));
        } else if (string.equals("rc")) {
            System.out.println("animation");
            //manager.changeState(new GameState(manager));
        }
    }
}