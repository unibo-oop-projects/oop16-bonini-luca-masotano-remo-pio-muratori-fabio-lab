package view.scene;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import view.MainGUI;

public class InitMenuScene extends Scene{

    
    //singleton
    private static InitMenuScene ims = new InitMenuScene();
    
    
    private InitMenuScene() {
        super(getParent(), MainGUI.getWidth(), MainGUI.getHeight());
        
        
        
    }

    private static Parent getParent() {
        
        VBox hb = new VBox();
        
        Button newGame = new Button("New Game");
        Button continueGame = new Button("Continue");
        continueGame.setDisable(true);
        Button options = new Button("Options");
        options.setDisable(true);
        Button credits = new Button("Credits");
        credits.setDisable(true);
       
        hb.getChildren().add(newGame);
        hb.getChildren().add(continueGame);
        hb.getChildren().add(options);
        hb.getChildren().add(credits);
        
        
        newGame.setOnAction(new EventHandler<ActionEvent>() {
            @Override public void handle(ActionEvent e) {
                MainGUI.getStage().setScene(InGameScene.getScene());
                System.out.println("start playing");
            }
        });
        
        hb.setAlignment(Pos.CENTER);
        
        BorderPane bp = new BorderPane();
        bp.setCenter(hb);
        return bp;
        
    }

    public static Scene getScene() {
        return ims;
    }
    
}
