package view.controller;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import view.GameViewImpl;
import view.render.CanvasDrawer;
import view.render.CanvasDrawerImpl;

/**
 * Dedicated GameState controller which mainly sets the canvas where to draw.
 */
public class GameStateController extends AbstractControllerFXML {

    private static final int MAXIMIZED_MAP_WIDTH = 200;
    private static final int MINIMIZED_MAP_WIDTH = 100;
    @FXML private FlowPane gameRoot;
    @FXML private Canvas roomCanvas;
    @FXML private Canvas mapCanvas;
    private CanvasDrawer drawer;

    protected void postInitialize() {
        drawer = new CanvasDrawerImpl(roomCanvas, mapCanvas);
        GameViewImpl.get().setDrawerReference(drawer);
    }

    @Override
    public Region getRoot() {
        return gameRoot;
    }

    public void resizeMap(final boolean magnify) {
        if (magnify) {
            mapCanvas.setWidth(MAXIMIZED_MAP_WIDTH);
            mapCanvas.setHeight(MAXIMIZED_MAP_WIDTH);
            mapCanvas.setOpacity(1);
        } else {
            mapCanvas.setWidth(MINIMIZED_MAP_WIDTH);
            mapCanvas.setHeight(MINIMIZED_MAP_WIDTH);
            mapCanvas.setOpacity(0.5);
        }
        drawer.draw();
    }
}
