package view.util;

import javafx.animation.FadeTransition;
import javafx.scene.Node;
import javafx.util.Duration;
import view.MainGUI;

public final class ViewStaticUtilities {

    public static final double STD_ANIMATION_DURATION = 300;
    private static FadeTransition transition;

    public static void fadeAnimation(double stdAnimationDuration, Node target, double from, double to) {
        transition = new FadeTransition();
        transition.setDuration(Duration.millis(ViewStaticUtilities.STD_ANIMATION_DURATION));
        transition.setNode(target);
        transition.setFromValue(from);
        transition.setToValue(to);
        transition.play();
    }

    public static void fadeAnimation(double stdAnimationDuration, Node target, double from, double to, Runnable r) {
        ViewStaticUtilities.fadeAnimation(stdAnimationDuration, target, from, to);

        transition.setOnFinished(e -> {
            r.run();
        });
    }

    public static void wipeSceneTree(MainGUI manager) {
        int sceneTreeSize = manager.getRoot().getChildren().size();
        if (sceneTreeSize > 0) {
            manager.getRoot().getChildren().remove(0, sceneTreeSize);
        }
    }
}
