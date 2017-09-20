package view.controller;

import java.util.Arrays;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import view.GameViewImpl;
import view.render.CanvasDrawer;
import view.render.CanvasDrawerImpl;

/**
 * Dedicated GameState controller which mainly sets the canvas where to draw.
 */
public class GameStateController extends AbstractControllerFXML {

    @FXML private FlowPane gameRoot;
    @FXML private Canvas roomCanvas;
    @FXML private Canvas mapCanvas;
    @FXML private Label infoLabel;

    private CanvasDrawer drawer;

    @FXML
    void initialize() {
        drawer = new CanvasDrawerImpl(roomCanvas, mapCanvas, infoLabel);
        GameViewImpl.get().setDrawerReference(drawer);
    }

    @Override
    public Region getRoot() {
        return gameRoot;
    }

    public void resizeMap(boolean magnify) {
        if (magnify) {
            mapCanvas.setWidth(200);
            mapCanvas.setHeight(200);
            mapCanvas.setOpacity(1);
        } else {
            mapCanvas.setWidth(100);
            mapCanvas.setHeight(100);
            mapCanvas.setOpacity(0.5);
        }

        drawer.draw();
    }
}
