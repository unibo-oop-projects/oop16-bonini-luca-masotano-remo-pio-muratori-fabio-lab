package view.state;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.controller.MenuStateController;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private MainGUI manager;
    private MenuStateController controller;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object.
     */
    public MenuState(final MainGUI manager) {
        this.manager = manager;
        FXMLLoader loader = new FXMLLoader();
        try {
            loader.load(getClass().getResourceAsStream("/view/scene/menuScreen.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        this.controller = loader.<MenuStateController>getController();
        controller.initController(manager);
    }

    @Override
    public void handleGameEvent(final String string) {

    }

    @Override
    public void handleKeyEvent(final KeyEvent e) {

    }

    @Override
    public void modifySceneTree() {
        int sceneTreeSize = this.manager.getRoot().getChildren().size();
        if (sceneTreeSize > 0) {
            this.manager.getRoot().getChildren().remove(0, sceneTreeSize);
        }
        this.manager.getRoot().getChildren().add(controller.getRoot());
    }
}