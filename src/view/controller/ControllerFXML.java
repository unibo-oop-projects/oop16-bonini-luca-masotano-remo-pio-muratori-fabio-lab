package view.controller;

import javafx.scene.Parent;
import view.MainGUI;

public interface ControllerFXML {

    void initController(MainGUI mainReference);

    Parent getRoot();
}
