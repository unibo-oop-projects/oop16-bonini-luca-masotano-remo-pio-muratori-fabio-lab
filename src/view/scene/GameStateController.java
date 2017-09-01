package view.scene;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.AnchorPane;
import view.GameViewImpl;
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
    private void initialize() {
        GameViewImpl.get().setDrawerReference(new CanvasDrawerImpl(roomCanvas));
    }

    /**
     * Initialize the necessary to display the game.
     * 
     * @param manager
     *          the class who manage the view
     */
    public void initData(final MainGUI manager) {
        manager.getStage().widthProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(final ObservableValue<? extends Number> observableValue, final Number number, final Number number2) {
                System.out.println(number2);
            }
        });

        manager.getStage().heightProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(final ObservableValue<? extends Number> observableValue, final Number number, final Number number2) {
                System.out.println(number2);
            }
        });
    }

}
