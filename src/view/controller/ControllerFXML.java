package view.controller;

import javafx.scene.layout.Region;

public interface ControllerFXML {

    Region getRoot();

    void closeAnimation(Runnable action);

    void openAnimation();
}
