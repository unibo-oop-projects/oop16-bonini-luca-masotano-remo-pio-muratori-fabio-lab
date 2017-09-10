package util;

import java.io.IOException;
import java.util.Objects;

import javafx.fxml.FXMLLoader;
import view.controller.ControllerFXML;

public final class ResourceLoader {

    private static ResourceLoader singleton;

    private ResourceLoader() { }

    public static ResourceLoader get() {
        if (Objects.isNull(singleton)) {
            singleton = new ResourceLoader();
        }
        return singleton;
    }

    public ControllerFXML loadFXML(String path) {
        ControllerFXML controller;
        final FXMLLoader loader = new FXMLLoader();
        try {
            loader.load(getClass().getResourceAsStream(path));
        } catch (IOException e) {
            e.printStackTrace();
        }
        controller = loader.getController();
        return controller;
    }
}
