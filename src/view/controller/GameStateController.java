package view.controller;

import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import view.GameViewImpl;
import view.MainGUI;
import view.render.CanvasDrawerImpl;

/**
 * Dedicated GameState controller which mainly sets the canvas where to draw.
 */
public class GameStateController implements ControllerFXML {

    @FXML
    private Pane gameRoot;

    @FXML
    private Canvas roomCanvas;

    @FXML
    private Label infoLabel;

    @Override
    public void initController(final MainGUI mainReference) {
        GameViewImpl.get().setDrawerReference(new CanvasDrawerImpl(roomCanvas, infoLabel));
        roomCanvas.heightProperty().bind(mainReference.getStage().getScene().heightProperty());
        roomCanvas.widthProperty().bind(mainReference.getStage().getScene().widthProperty());
    }

    @Override
    public Parent getRoot() {
        return gameRoot;
    }

    public void roomChange() {
        System.out.println("mega animation");
    }
}
