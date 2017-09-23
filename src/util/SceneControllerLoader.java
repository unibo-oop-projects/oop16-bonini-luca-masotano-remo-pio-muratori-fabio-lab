package util;

import util.ProxySceneControllerLoader.FxmlID;
import view.controller.ControllerFXML;

public interface SceneControllerLoader {

    /**
     * Getter of an Image object.
     * 
     * @param identifier
     *          the FXML file identifier used in the FxmlID enum to identify a specific file
     * @return
     *          an initialized javafx controller relative to the specific fxml
     */
    ControllerFXML getController(FxmlID identifier);
}
