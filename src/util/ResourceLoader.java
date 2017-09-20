package util;

import java.io.IOException;
import java.util.Objects;

import javafx.fxml.FXMLLoader;
import view.controller.ControllerFXML;

/**
 * Class used to provide resources and internaly keep them for future uses.
 */
public final class ResourceLoader {

    private static ResourceLoader singleton;

    private ResourceLoader() { }

    /**
     * Getter of the singleton of this class.
     * 
     * @return
     *          a ResourceLoader object 
     */
    public static ResourceLoader get() {
        if (Objects.isNull(singleton)) {
            singleton = new ResourceLoader();
        }
        return singleton;
    }

    /**
     * Getter of an Image object.
     * 
     * @param identifier
     *          the FXML file identifier used in the FxmlID enum to identify a specific file
     * @return
     *          an initialized javafx controller relative to the specific fxml
     */
    public ControllerFXML loadFXML(final FxmlID identifier) {
        ControllerFXML controller = null;
        FXMLLoader loader = null;

        try {
            loader = new FXMLLoader();
            loader.load(getClass().getResourceAsStream("/view/scene/" + identifier.getFileName()));
            controller = loader.getController();
        } catch (IOException e) {
            e.printStackTrace();
        }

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

        FxmlID(final String file) {
            this.file = file;
        }

        private String getFileName() {
            return file;
        }
    }
}
