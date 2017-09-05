package view.state;

import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.controller.OptionsController;
import view.util.ViewStaticUtilities;

public class OptionsState implements ViewState {

    private MainGUI manager;
    private OptionsController controller;

    public OptionsState(final MainGUI manager) {
        this.manager = manager;
        controller = (OptionsController) ViewStaticUtilities.get().loadFXML("/view/scene/optionsScreen.fxml", manager);
    }
    @Override
    public void handleKeyEvent(final KeyEvent e) {

    }

    @Override
    public void handleGameEvent(final String string) {

    }

    @Override
    public void modifySceneTree() {
        this.manager.getRoot().getChildren().add(controller.getRoot());
    }

}
