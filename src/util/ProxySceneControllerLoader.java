package util;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import javafx.fxml.FXMLLoader;
import view.controller.ControllerFXML;

/**
 * Class used to provide resources and internaly keep them for future uses.
 */
public final class ProxySceneControllerLoader implements SceneControllerLoader{

    private Map<FxmlID, ControllerFXML> loadedControllers;
    private RealSceneControllerLoader realLoader;
    private static ProxySceneControllerLoader singleton;

    private ProxySceneControllerLoader() { 
        this.realLoader = new RealSceneControllerLoader("/view/scene/");
        this.loadedControllers = new HashMap<>();
    }

    /**
     * Getter of the singleton of this class.
     * 
     * @return
     *          a ProxySceneControllerLoader object 
     */
    public static ProxySceneControllerLoader get() {
        if (Objects.isNull(singleton)) {
            singleton = new ProxySceneControllerLoader();
        }
        return singleton;
    }

    @Override
    public ControllerFXML getController(final FxmlID identifier) {
        if (!loadedControllers.containsKey(identifier)) {
            this.loadedControllers.put(identifier, this.realLoader.getController(identifier));
        }
        return this.loadedControllers.get(identifier);
    }

    private class RealSceneControllerLoader implements SceneControllerLoader {

        private final String pathToFile;

        /**
         * Constructor of this class.
         * 
         * @param pathToFile
         *              the initial path to locate where the FXML files are stored
         */
        RealSceneControllerLoader(final String pathToFile) {
            this.pathToFile = pathToFile;
        }

        @Override
        public ControllerFXML getController(final FxmlID identifier) {
            ControllerFXML controller = null;
            FXMLLoader loader = null;
            try {
                loader = new FXMLLoader();
                loader.load(getClass().getResourceAsStream(this.pathToFile + identifier.getFileName()));
                controller = loader.getController();
            } catch (IOException e) {
                e.printStackTrace();
            }

            return controller;
        }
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
