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
import view.state.MenuState;
import view.util.ViewStaticUtilities;

/**
 * Controller of the optionsScreen FXML file.
 */
public class OptionsController implements ControllerFXML {

    @FXML
    private FlowPane optionsRoot;

    @FXML
    private BorderPane contents;

    @FXML
    private ComboBox<String> resolutionComboBox;

    @FXML
    private ComboBox<String> fpsComboBox;

    @FXML
    private Button closeButton;

    private MainGUI mainReference;
    private boolean temp = false;

    @FXML
    void closeButtonPressed(final ActionEvent event) {
        fadeOut();
    }

    @FXML
    private void initialize() {
        fpsComboBox.getSelectionModel().selectFirst();
        resolutionComboBox.getSelectionModel().selectFirst();
        ViewStaticUtilities.fadeAnimation(ViewStaticUtilities.STD_ANIMATION_DURATION, this.optionsRoot, 0, 1);
        optionsRoot.setOnMouseClicked(e -> {
            if (!temp) {
                fadeOut();
            }
            temp = false;
        });
        contents.setOnMouseClicked(e -> {
            temp = true;
        });
    }

    @Override
    public void initController(final MainGUI mainReference) {
        this.mainReference = mainReference;
    }

    @Override
    public Parent getRoot() {
        return optionsRoot;
    }

    private void fadeOut() {
        GameViewImpl.get().setFPSSelected(Integer.parseInt(fpsComboBox.getValue()));

        ViewStaticUtilities.fadeAnimation(
                ViewStaticUtilities.STD_ANIMATION_DURATION, 
                this.optionsRoot, 
                1, 
                0, 
                () -> mainReference.previousState());
    }
}
