package view;

import java.util.Stack;

import javafx.scene.Scene;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import view.util.ViewStaticUtilities;

public class SceneManager {

    private static SceneManager singleton = new SceneManager();
    private Stage stage;
    private StackPane root;
    private Stack<Region> regionStack = new Stack<>();

    public static SceneManager get() {
        return singleton;
    }

    public void init(Stage stage) {
        this.stage = stage;
        root = new StackPane();
        stage.setResizable(false);
        stage.setTitle("Like A Bullet");
        stage.setScene(new Scene(root));
        setRootSize();
        stage.getScene().getStylesheets().add("style.css");
    }

    public void setStackHead(Region firstLayer) {
        this.regionStack.clear();
        this.regionStack.push(firstLayer);
        this.root.getChildren().removeAll(this.root.getChildren());
        this.pushLayer(firstLayer);
    }

    public void pushLayer(final Region layer) {
        this.regionStack.push(layer);
        this.bindToRoot(layer);
        this.root.getChildren().add(layer);
    }

    public void popLayer() {
        this.root.getChildren().remove(this.regionStack.lastElement());
        this.regionStack.pop();
    }

    public void setRootSize() {
        this.root.setPrefSize(ViewStaticUtilities.getSelectedResolution().getX(),
                ViewStaticUtilities.getSelectedResolution().getY());
        this.stage.sizeToScene();
        this.stage.centerOnScreen();
    }

    private void bindToRoot(final Region layer) {
        layer.prefWidthProperty().bind(root.prefWidthProperty());
        layer.prefHeightProperty().bind(root.prefHeightProperty());
    }
}
