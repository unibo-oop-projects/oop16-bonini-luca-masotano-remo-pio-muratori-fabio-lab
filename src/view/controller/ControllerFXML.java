package view.controller;

import javafx.scene.Parent;
import javafx.scene.layout.Region;
import view.MainGUI;

public interface ControllerFXML {

    void initController(MainGUI mainReference);

    Region getRoot();
}
