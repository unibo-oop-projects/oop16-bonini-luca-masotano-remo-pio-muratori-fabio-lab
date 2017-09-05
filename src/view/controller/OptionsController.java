package view.controller;


import javafx.animation.FadeTransition;
import javafx.animation.PathTransition;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.util.Duration;
import view.MainGUI;

/**
 * Controller of the optionsScreen FXML file.
 */
public class OptionsController implements ControllerFXML {

    @FXML
    private FlowPane optionsRoot;

    @FXML
    private BorderPane contents;

    @FXML
    private ComboBox<?> resolutionComboBox;

    @FXML
    private ComboBox<?> fpsComboBox;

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
        /*
        FadeTransition transition = new FadeTransition();
        transition.setDuration(Duration.millis(300));
        transition.setNode(optionsRoot);
        transition.setFromValue(0);
        transition.setToValue(1);
        transition.play();
         */

        Path path = new Path();
        path.getElements().add(new MoveTo(20,20));
        path.getElements().add(new CubicCurveTo(380, 0, 380, 120, 200, 120));
        path.getElements().add(new CubicCurveTo(0, 120, 0, 240, 380, 240));
        PathTransition pathTransition = new PathTransition();
        pathTransition.setDuration(Duration.millis(4000));
        pathTransition.setPath(path);
        pathTransition.setNode(contents);
        pathTransition.setOrientation(PathTransition.OrientationType.ORTHOGONAL_TO_TANGENT);
        pathTransition.setCycleCount(Timeline.INDEFINITE);
        pathTransition.setAutoReverse(true);
        pathTransition.play();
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
        FadeTransition transition = new FadeTransition();
        transition.setDuration(Duration.millis(300));
        transition.setNode(optionsRoot);
        transition.setFromValue(1);
        transition.setToValue(0);

        transition.setOnFinished(e -> {
            mainReference.getRoot().getChildren().remove(optionsRoot);
        });
        transition.play();
    }
}
