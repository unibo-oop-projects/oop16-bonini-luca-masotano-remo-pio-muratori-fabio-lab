package view.scene;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.util.Duration;
import view.MainGUI;

/**
 * Input manager during game.
 * View side of the View-Controller Observer.
 */
public class InGameEventHandler {
    private static final double TIMESTEP = 0.017;

    private Set<KeyCode> kset = new TreeSet<>();

    /**
     * Initialize the object and provide key input handling.
     * @param scene
     *                  needed to link events to the scene.
     */
    public InGameEventHandler(final Scene scene) {
        scene.setOnKeyPressed(e-> {
            if (!kset.contains(e.getCode()) && e.getCode() != KeyCode.ESCAPE) {
                kset.add(e.getCode());
            } else {
                if (e.getCode().equals(KeyCode.ESCAPE)) {
                    MainGUI.get().setInGame(false);
                    MainGUI.get().getInputHandler().viewObserver("stop");
                    MainGUI.get().getStage().setScene(new PauseScene());
                    InGameScene.stopRendering();
                }
            }
        });
        scene.setOnKeyReleased(e-> {
            if (kset.contains(e.getCode())) {
                kset.remove(e.getCode());
            }
        });

        setKeySender();
    }

    /**
     * Send input periodically to the controller observer 
     */
    private void setKeySender() {
        Timeline gameLoop = new Timeline();
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        KeyFrame kf = new KeyFrame(
                Duration.seconds(TIMESTEP),
                new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(final ActionEvent arg0) {
                        MainGUI.get().getInputHandler().viewObserver(kset);
                    }
                });

        gameLoop.getKeyFrames().add(kf);
        gameLoop.play();

    }
}
