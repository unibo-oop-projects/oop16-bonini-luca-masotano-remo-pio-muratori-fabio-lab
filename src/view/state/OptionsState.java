package view.state;

import java.io.IOException;

import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.controller.OptionsController;

public class OptionsState implements ViewState {

    private MainGUI manager;
    private OptionsController controller;

    public OptionsState(final MainGUI manager) {
        this.manager = manager;
        FXMLLoader loader = new FXMLLoader();
        try {
            loader.load(getClass().getResourceAsStream("/view/scene/optionsScreen.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.controller = loader.<OptionsController>getController();
        this.controller.initController(manager);
    }
    @Override
    public void handleKeyEvent(final KeyEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void handleGameEvent(final String string) {
        // TODO Auto-generated method stub

    }

    @Override
    public void modifySceneTree() {
        this.manager.getRoot().getChildren().add(controller.getRoot());
    }

}
