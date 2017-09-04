package view.controller;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.AnchorPane;
import view.MainGUI;

/**
 * Controller of the optionsScreen FXML file.
 */
public class OptionsController implements ControllerFXML {

    @FXML
    private AnchorPane optionsRoot;

    @FXML
    private ComboBox<?> resolutionComboBox;

    @FXML
    private ComboBox<?> fpsComboBox;

    @FXML
    private Button closeButton;

    private MainGUI mainReference;

    @FXML
    void closeButtonPressed(final ActionEvent event) {
        mainReference.getRoot().getChildren().remove(optionsRoot);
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
