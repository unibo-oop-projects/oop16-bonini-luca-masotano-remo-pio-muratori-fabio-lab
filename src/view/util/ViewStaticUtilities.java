package view.util;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Consumer;

import javafx.animation.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.util.Duration;
import view.MainGUI;
import view.controller.ControllerFXML;

public final class ViewStaticUtilities {

    public static final double STD_ANIMATION_DURATION = 300;
    private static ViewStaticUtilities singleton;
    private static FadeTransition transition;


    private ViewStaticUtilities() { }

    public static ViewStaticUtilities get() {
        if (Objects.isNull(singleton)) {
            singleton = new ViewStaticUtilities();
        }
        return singleton;
    }

    public ControllerFXML loadFXML(String path, MainGUI manager) {
        ControllerFXML controller;
        final FXMLLoader loader = new FXMLLoader();
        try {
            loader.load(getClass().getResourceAsStream(path));
        } catch (IOException e) {
            e.printStackTrace();
        }

        controller = loader.getController();
        controller.initController(manager);
        return controller;
    }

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
