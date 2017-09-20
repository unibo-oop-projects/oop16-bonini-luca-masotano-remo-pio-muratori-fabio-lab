package view.controller;

import java.util.List;

import controller.event.ButtonEventImpl;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.layout.Region;
import view.MainGUI;

public abstract class AbstractControllerFXML implements ControllerFXML {

    @Override
    public abstract Region getRoot();

    public void setButtonCommonBehaviour(List<Button> sceneButtons, String sceneName) {
        this.getRoot().addEventFilter(ActionEvent.ACTION, e -> {
            sceneButtons.stream().forEach(e2 -> {
                if (e2.equals(e.getTarget())) {
                    MainGUI.get().sendViewEvent(new ButtonEventImpl(e2.getText().toUpperCase(), sceneName));
                }
            });
        });
    }
}
