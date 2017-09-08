package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import view.GameViewImpl;
import view.MainGUI;
import view.util.ViewStaticUtilities;

/**
 * Controller of the optionsScreen FXML file.
 */
public class OptionsController implements ControllerFXML {

    @FXML private FlowPane optionsRoot;
    @FXML private BorderPane contents;
    @FXML private ComboBox<String> resolutionComboBox;
    @FXML private ComboBox<String> fpsComboBox;
    @FXML private Button applyButton;
    @FXML private Button exitButton;
    private MainGUI mainReference;
    @FXML
    void applyButtonPressed(final ActionEvent event) {
        GameViewImpl.get().setFPSSelected(Integer.parseInt(fpsComboBox.getValue()));

        if (resolutionComboBox.getValue().equals("800x450")) {
            this.mainReference.getRoot().setPrefSize(800, 450);
        } else if (resolutionComboBox.getValue().equals("1280x720")) {
            this.mainReference.getRoot().setPrefSize(1280, 720);
        } else if (resolutionComboBox.getValue().equals("1600x900")) {
            this.mainReference.getRoot().setPrefSize(1600, 900);
        } 
        this.mainReference.getStage().sizeToScene();
        this.mainReference.getStage().centerOnScreen();
    }

    @FXML
    void exitButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(
                ViewStaticUtilities.STD_ANIMATION_DURATION, 
                this.optionsRoot, 
                1, 
                0, 
                () -> mainReference.previousState());
    }

    @FXML
    private void initialize() {
        ViewStaticUtilities.fadeAnimation(ViewStaticUtilities.STD_ANIMATION_DURATION, this.optionsRoot, 0, 1);
    }

    @Override
    public void initController(final MainGUI mainReference) {
        this.mainReference = mainReference;
    }

    @Override
    public Parent getRoot() {
        return optionsRoot;
    }
}
