package view;

import java.util.Stack;

import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import util.Pair;
import view.util.ViewStaticUtilities;

/**
 * Manage the scene contents display.
 */
public class SceneManager {

    private static SceneManager singleton = new SceneManager();
    private Stage stage;
    private StackPane root;
    private Stack<Region> regionStack = new Stack<>();
    private double scaleFactor = 0;

    public void init(Stage stage) {
        this.stage = stage;
        root = new StackPane();
        stage.setResizable(false);
        stage.setTitle("Like A Bullet");
        this.root.setPrefSize(ViewStaticUtilities.getSelectedResolution().getX(), ViewStaticUtilities.getSelectedResolution().getY());
        Scene scene = new Scene(root);
        stage.setScene(scene);

        Font.loadFont(this.getClass().getClassLoader().getResourceAsStream("fonts/upheavtt.ttf"), 10);
        stage.getScene().getStylesheets().add("stylesheets/style.css");
        scaleRootContents();
    }

    public void setStackHead(Region firstLayer) {
        this.regionStack.clear();
        this.regionStack.push(firstLayer);
        this.root.getChildren().removeAll(this.root.getChildren());
        this.pushLayer(firstLayer);
        this.scaleRootContents();
    }

    public void pushLayer(final Region layer) {
        this.regionStack.push(layer);
        this.root.getChildren().add(layer);
        this.scaleRootContents();
    }

    public void popLayer() {
        this.root.getChildren().remove(this.regionStack.lastElement());
        this.regionStack.pop();
    }

    public void scaleRootContents() {

        Pair<Integer, Integer> res = ViewStaticUtilities.getSelectedResolution();

        this.scaleFactor = res.getX() / 800.0;

        this.root.setPrefSize(res.getX(), res.getY());

        this.root.getChildren().stream().forEach(e -> {
            e.setScaleX(res.getX() / 800.0);
            e.setScaleY(res.getY() / 450.0);
        });
        this.stage.sizeToScene();
        this.stage.centerOnScreen();
    }

    public double getScaleFacrot() {
        return scaleFactor;
    }
    
    public static SceneManager get() {
        return singleton;
    }
}
