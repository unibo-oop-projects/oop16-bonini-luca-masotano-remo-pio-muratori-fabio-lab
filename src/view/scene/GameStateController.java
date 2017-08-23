package view.scene;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.AnchorPane;
import view.MainGUI;
import view.render.CanvasDrawerImpl;

public class GameStateController {

    @FXML
    private AnchorPane rootContainer;

    @FXML
    private Canvas roomCanvas;

    @FXML
    private Canvas mapCanvas;

    @FXML
    private Label secondaryInfoLabel;

    @FXML
    private Label mainInfoLabel;

    @FXML
    private ProgressBar playerLifeBar;

    /**
     * Initialize the necessary to display the game.
     * 
     * @param manager
     *          the class who manage the view
     */
    public void initData(final MainGUI manager) {
        CanvasDrawerImpl.getSingleton().setContents(roomCanvas, mapCanvas, playerLifeBar);
    }

}
