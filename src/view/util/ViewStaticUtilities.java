package view.util;

import java.io.IOException;
import java.util.Objects;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import view.MainGUI;
import view.controller.ControllerFXML;

public final class ViewStaticUtilities {

    private static ViewStaticUtilities singleton;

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
}
