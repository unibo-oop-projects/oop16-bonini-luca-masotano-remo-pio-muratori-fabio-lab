package util;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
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

    public ControllerFXML loadFXML(FxmlID file) {
        ControllerFXML controller;
        FXMLLoader loader = null;

        try {
            loader = new FXMLLoader();
            loader.load(getClass().getResourceAsStream("/view/scene/" + file.getFileName()));
        } catch (IOException e) {
            e.printStackTrace();
        }

        controller = loader.getController();
        return controller;
    }

    public enum FxmlID {
        CREDITS("CreditsScreen.fxml"),
        GAME("GameScreen.fxml"),
        HELP("HelpScreen.fxml"),
        MENU("MenuScreen.fxml"),
        OPTIONS("OptionsScreen.fxml"),
        GAME_OVER("GameOverScreen.fxml"),
        PAUSE("PauseScreen.fxml");

        private String file;

        private FxmlID(String file) {
            this.file = file;
        }

        public String getFileName() {
            return file;
        }
    }
}
