package view.state;

import javafx.scene.input.KeyEvent;
import view.MainGUI;
import view.controller.MenuStateController;
import view.util.ViewStaticUtilities;

/**
 * The first scene used by the stage.
 */
public final class MenuState implements ViewState {

    private MainGUI manager;
    private MenuStateController controller = null;

    /**
     * Set the parent contents.
     * 
     * @param manager
     *          the MainGUI object.
     */
    public MenuState(final MainGUI manager) {
        this.manager = manager;

        controller = (MenuStateController) ViewStaticUtilities.get().loadFXML("/view/scene/menuScreen.fxml", manager);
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