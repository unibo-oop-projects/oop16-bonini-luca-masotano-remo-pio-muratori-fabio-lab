package view.scene;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.AnchorPane;
import view.MainGUI;
import view.render.CanvasDrawerImpl;

/**
 * Dedicated GameState controller which mainly sets the canvas where to draw.
 */
public class GameStateController {

    @FXML
    private AnchorPane rootContainer;

    @FXML
    private Canvas roomCanvas;

    @FXML
    private Canvas mapCanvas;

    /**
     * Initialize the necessary to display the game.
     * 
     * @param manager
     *          the class who manage the view
     */
    public void initData(final MainGUI manager) {
        CanvasDrawerImpl.getSingleton().setContents(roomCanvas, mapCanvas);
    }

}
