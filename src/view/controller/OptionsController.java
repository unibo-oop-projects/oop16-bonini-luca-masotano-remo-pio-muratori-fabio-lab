package view.controller;

import java.util.Arrays;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Region;
import util.Pair;
import view.MainGUI;
import view.SceneManager;
import view.util.ViewStaticUtilities;

/**
 * Controller of the optionsScreen FXML file.
 */
public class OptionsController extends AbstractControllerFXML {

    @FXML private FlowPane optionsRoot;
    @FXML private BorderPane contents;
    @FXML private ComboBox<String> resolutionComboBox;
    @FXML private ComboBox<String> fpsComboBox;
    @FXML private CheckBox godModeCheckBox;
    @FXML private Button applyButton;
    @FXML private Button exitButton;

    private static final Pair<Integer, Integer> LOW_RESOLUTION = new Pair<>(800, 450);
    private static final Pair<Integer, Integer> MEDIUM_RESOLUTION = new Pair<>(1280, 720);
    private static final Pair<Integer, Integer> HIGH_RESOLUTION = new Pair<>(1600, 900);

    @FXML
    void applyButtonPressed(final ActionEvent event) {
        String selectedResolution = resolutionComboBox.getValue();
        if (selectedResolution.equals("800x450")) {
            ViewStaticUtilities.setSelectedResolution(LOW_RESOLUTION);
        } else if (selectedResolution.equals("1280x720")) {
            ViewStaticUtilities.setSelectedResolution(MEDIUM_RESOLUTION);
        } else if (selectedResolution.equals("1600x900")) {
            ViewStaticUtilities.setSelectedResolution(HIGH_RESOLUTION);
        }

        ViewStaticUtilities.setSelectedFPS(Integer.parseInt(fpsComboBox.getSelectionModel().getSelectedItem()));
        ViewStaticUtilities.setGodMode(godModeCheckBox.isSelected());

        SceneManager.get().scaleRootContents();
        //temporary
        MainGUI.get().popState();
    }

    @FXML
    void exitButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(
                this.optionsRoot, 1, 0, () ->  MainGUI.get().popState());
    }

    @FXML
    private void initialize() {
        ViewStaticUtilities.fadeAnimation(this.optionsRoot, 0, 1);
        resolutionComboBox.setValue(ViewStaticUtilities.getSelectedResolution().getX() + "x" + ViewStaticUtilities.getSelectedResolution().getY());
        fpsComboBox.setValue(ViewStaticUtilities.getSelectedFPS() + "");
        godModeCheckBox.setSelected(ViewStaticUtilities.getGodMode());
    }

    @Override
    public Region getRoot() {
        return optionsRoot;
    }
}
