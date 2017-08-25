package view.scene;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import view.MainGUI;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private BorderPane root;
    private MainGUI manager;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public MenuState(final MainGUI manager) {

        this.manager = manager;
        
        final FXMLLoader loader = new FXMLLoader();
        final String fxmlDocPath = "res/view/mainMenu/mainMenuFXML.fxml";
        FileInputStream fxmlStream = null;
        try {
            fxmlStream = new FileInputStream(fxmlDocPath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        try {
            this.root = (BorderPane) loader.load(fxmlStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        final MenuStateController controller = 
                loader.<MenuStateController>getController();
        controller.initData(manager);
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleKeyRelease(final KeyEvent e) {

    }

    @Override
    public void handleKeyPress(final KeyEvent e) {

    }

    @Override
    public void handleGameEvent(final String string) {
        if (string.equals("gs")) {
            manager.changeState(new GameState(manager));
        } else if (string.equals("r")) {
            manager.changeState(new GameState(manager));
        }
    }
}
