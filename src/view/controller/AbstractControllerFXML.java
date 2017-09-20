package view.controller;

import java.util.List;

import controller.event.ButtonEventImpl;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import javafx.util.Duration;
import view.MainGUI;

public abstract class AbstractControllerFXML implements ControllerFXML {

    private static final int STD_TRANSITION_TIME = 300;
    private static final int FAST_TRANSITION_TIME = 50;
    private static final int SLOW_TRANSITION_TIME = 50;
    private FadeTransition transition;

    @Override
    public abstract Region getRoot();

    public void setButtonCommonBehaviour(List<Button> sceneButtons, String sceneName) {
        this.getRoot().addEventFilter(ActionEvent.ACTION, e -> {
            sceneButtons.stream().forEach(e2 -> {
                if (e2.equals(e.getTarget())) {
                    MainGUI.get().sendViewEvent(new ButtonEventImpl(e2.getText().toUpperCase(), sceneName));
                }
            });
        });
    }

    public void fadeAnimation(Node target, double from, double to) {
        transition = new FadeTransition();
        transition.setDuration(Duration.millis(STD_TRANSITION_TIME));
        transition.setNode(target);
        transition.setFromValue(from);
        transition.setToValue(to);
        transition.play();
    }

    public void fadeAnimation(Node target, double from, double to, Runnable r) {
        this.fadeAnimation(target, from, to);

        transition.setOnFinished(e -> {
            r.run();
        });
    }
}
