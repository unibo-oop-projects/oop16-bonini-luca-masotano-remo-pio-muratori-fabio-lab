package view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;

public class InitMenuScene {
    private static InitMenuScene ims = new InitMenuScene();

    public static InitMenuScene getInitMenuScene() {
        return ims;
    }

    public Scene getScene(MainGUI mainGUI) {
        VBox hb = new VBox();
        hb.setPrefSize(mainGUI.getWidth(), mainGUI.getHeight());   
        
        FlowPane fl = new FlowPane();
        
        fl.setPrefSize(mainGUI.getWidth(), mainGUI.getHeight());
        
        Label l = new Label("Cose 1");
        fl.getChildren().addAll(l, new Button("1"));
        hb.getChildren().add(fl);
        
        Button b = new Button("play");
        b.setOnKeyPressed(e-> {
            if (e.getCode() == KeyCode.ENTER) {
                mainGUI.setGuiState(ViewGUIStates.inGame);
            }
        });
        b.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                mainGUI.setGuiState(ViewGUIStates.inGame);
            }
        });
        
        hb.getChildren().add(b);

        return new Scene(hb);
    }

}
