package view.scene;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;

import controller.Input;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import view.MainGUI;
import view.ViewEvent;
import view.ViewEvent.EventType;

/**
 * The scene used by the stage during the game.
 */
public final class GameState implements ViewState {

    private Parent root;
    private MainGUI manager;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object. 
     */
    public GameState(final MainGUI manager) {

        this.manager = manager;
        this.manager.setGameRunning(true);
        /*
        final FXMLLoader loader = new FXMLLoader();
        final String fxmlDocPath = "res/view/game/gameFXML.fxml";
        FileInputStream fxmlStream = null;
        try {
            fxmlStream = new FileInputStream(fxmlDocPath);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        try {
            this.root = (AnchorPane) loader.load(fxmlStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
         */

        FXMLLoader loader = new FXMLLoader();
        try {
            root =  loader.load(getClass().getResourceAsStream("/view/game/gameFXML.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        final GameStateController controller = 
                loader.<GameStateController>getController();
        controller.initData(manager);

        /*
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("view/MainLayout.fxml"));
        AnchorPane personOverview = (AnchorPane) loader.load();
         */
        /*
        FXMLLoader loader=new FXMLLoader(Main.class.getResource("views/MainFrame.fxml"));
        AnchorPane rootpane=(AnchorPane) loader.load();
         */
        /*
        Pane newLoadedPane = FXMLLoader.load(getClass().getResource("/application/fxml2.fxml"));
        secPane.getChildren().add(newLoadedPane); 
         */
    }

    @Override
    public Parent getRoot() {
        return root;
    }

    @Override
    public void handleKeyRelease(final KeyEvent e) {
        manager.sendEvent(new ViewEvent(EventType.KEY_RELEASED, e.getCode().toString().toUpperCase()));

        if (e.getCode().equals(KeyCode.ESCAPE)) {
            manager.changeState(new PauseState(manager));
        }
    }

    @Override
    public void handleKeyPress(final KeyEvent e) {
        manager.sendEvent(new ViewEvent(EventType.KEY_PRESSED,  e.getCode().toString().toUpperCase()));
    }

    @Override
    public void handleGameEvent(final String string) {
        if (string.equals("go")) {
            manager.setGameRunning(false);
            manager.changeState(new MenuState(manager));
        }
    }
}