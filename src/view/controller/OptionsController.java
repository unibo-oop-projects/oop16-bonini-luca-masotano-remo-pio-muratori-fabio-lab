package view.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.stage.Screen;
import util.Pair;
import view.GameViewImpl;
import view.MainGUI;
import view.state.MenuState;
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
    private MainGUI manager;

    private static final int STD_FPS = 60;
    private static int selectedFPS = STD_FPS;
    private static final Pair<Integer, Integer> LOW_RESOLUTION = new Pair<>(800, 450);
    private static final Pair<Integer, Integer> MEDIUM_RESOLUTION = new Pair<>(1280, 720);
    private static final Pair<Integer, Integer> HIGH_RESOLUTION = new Pair<>(1600, 900);
    private static Pair<Integer, Integer> selectedResolution = MEDIUM_RESOLUTION;

    @FXML
    void applyButtonPressed(final ActionEvent event) {
        String selectedResolution = resolutionComboBox.getValue();
        if (selectedResolution.equals("800x450")) {
            this.manager.getRoot().setPrefSize(LOW_RESOLUTION.getX(), LOW_RESOLUTION.getY());
        } else if (selectedResolution.equals("1280x720")) {
            this.manager.getRoot().setPrefSize(MEDIUM_RESOLUTION.getX(), MEDIUM_RESOLUTION.getY());
        } else if (selectedResolution.equals("1600x900")) {
            this.manager.getRoot().setPrefSize(HIGH_RESOLUTION.getX(), HIGH_RESOLUTION.getY());
        } 

        this.manager.getStage().sizeToScene();
        this.manager.getStage().centerOnScreen();

        selectedFPS = Integer.parseInt(fpsComboBox.getSelectionModel().getSelectedItem());
    }

    @FXML
    void exitButtonPressed(final ActionEvent event) {
        ViewStaticUtilities.fadeAnimation(
                this.optionsRoot, 
                1, 
                0, 
                () -> 
                this.manager.changeState(new MenuState(manager)));
    }

    @FXML
    private void initialize() {
        ViewStaticUtilities.fadeAnimation(this.optionsRoot, 0, 1);
    }

    @Override
    public void initController(final MainGUI mainReference) {
        this.manager = mainReference;
    }

    @Override
    public Parent getRoot() {
        return optionsRoot;
    }

    public static int getFPSSelected() {
        return selectedFPS;
    }
}
