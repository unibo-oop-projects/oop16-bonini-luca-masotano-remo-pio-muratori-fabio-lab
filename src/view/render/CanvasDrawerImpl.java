package view.render;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import model.Direction;
import model.map.Map;
import model.map.MyRoom;
import util.ImageLoader;
import util.Pair;

/**
 * An implementation of the interface CanvasDrawer.
 */
public final class CanvasDrawerImpl implements CanvasDrawer {

    private static final int PADDING = 10;
    private static final int CANVAS_STD_WIDTH = 800;
    private static final int CANVAS_STD_HEIGHT = 450;

    private static final int LIFE_WIDTH = 40;

    private static final double MAP_WIDTH = 120;
    private static final double MAP_ROOM_WIDTH = 20;

    private GraphicsContext gc;
    private Label infoLabel;

    private static double modelWidth;
    private static double modelHeight;
    private Map world;
    private java.util.Map<Pair<Integer, Integer>, String> temp = new HashMap<>();
    private Collection<ModelWrapper> staticCollection;
    private Collection<ModelWrapper> dynamicCollection;
    private int playerLife;

    /**
     * Constructor of the class CanvasDrawerImpl.
     * 
     * @param roomCanvas
     *          the main Canvas used in the game scene
     * @param infoLabel
     *          the label containing other infos
     */
    public CanvasDrawerImpl(final Canvas roomCanvas, final Label infoLabel) {
        this.gc = roomCanvas.getGraphicsContext2D();
        this.infoLabel = infoLabel;
    }

    @Override
    public void draw() {
        gc.drawImage(ImageLoader.get().getImage("floor.png"),
                0, 
                0, 
                gc.getCanvas().getWidth(), 
                gc.getCanvas().getHeight());
        this.drawStaticRoomContents();
        this.drawDynamicRoomContents();
        this.drawPlayerLife();
        this.drawMap();
    }

    @Override
    public void setStaticCollection(final List<ModelWrapper> collection) {
        this.staticCollection = collection;
    }

    @Override
    public void setDynamicCollection(final List<ModelWrapper> collection) {
        this.dynamicCollection = collection;
    }

    @Override
    public void setMap(final Map world) {
        this.world = world;
    }

    @Override
    public void setPlayerLife(final double life) {
        this.playerLife = (int) life;
    }

    @Override
    public void setInfo(final int fps) {
        this.infoLabel.setText(fps + "");
    }

    private void drawStaticRoomContents() {
        for (final ModelWrapper elem : staticCollection) {
            gc.drawImage(
                    ImageLoader.get().getImage(elem.getImg()),
                    this.convertModelX(elem.getX()), 
                    this.convertModelY(elem.getY()), 
                    this.convertModelX(elem.getWidth()), 
                    this.convertModelY(elem.getHeight()));
        }
    }

    private void drawDynamicRoomContents() {
        for (final ModelWrapper elem : dynamicCollection) {
            gc.drawImage(
                    ImageLoader.get().getImage(elem.getImg()),
                    this.convertModelX(elem.getX() - elem.getWidth() / 2), 
                    this.convertModelY(elem.getY() - elem.getHeight() / 2), 
                    this.convertModelX(elem.getWidth()), 
                    this.convertModelY(elem.getHeight()));
        }
    }

    private void drawPlayerLife() {
        for (int i = 0; i < playerLife; i++) {
            gc.drawImage(
                    ImageLoader.get().getImage("fullheart.png"),
                    this.convertViewX(10  + (LIFE_WIDTH / 2 + 10) * i), 
                    this.convertViewY(10), 
                    this.convertViewX(LIFE_WIDTH / 2), 
                    this.convertViewY(LIFE_WIDTH / 2));
        }
    }

    private void drawMap() {
        double mapX = CANVAS_STD_WIDTH - MAP_WIDTH - PADDING;
        double mapY = PADDING;

        recursiveExplore(world.getCurrentRoom(), null, 0, 0);

        gc.setFill(Color.rgb(50, 50, 50, 0.5));
        gc.drawImage(
                ImageLoader.get().getImage("mapborder.png"),
                this.convertViewX(mapX), 
                this.convertViewY(mapY), 
                this.convertViewX(MAP_WIDTH), 
                this.convertViewY(MAP_WIDTH));

        double roomTrueXLenght = this.convertViewX(MAP_ROOM_WIDTH);
        double roomTrueYLenght = this.convertViewY(MAP_ROOM_WIDTH);
        for (Entry<Pair<Integer, Integer>, String> elem : temp.entrySet()) {

            double xPos = elem.getKey().getX() * MAP_ROOM_WIDTH + mapX + MAP_WIDTH / 2 - MAP_ROOM_WIDTH / 2;
            double yPos = elem.getKey().getY() * MAP_ROOM_WIDTH + mapY + MAP_WIDTH / 2 - MAP_ROOM_WIDTH / 2;

            if (!(xPos < mapX  || yPos < mapY || xPos + MAP_ROOM_WIDTH > mapX + MAP_WIDTH || yPos + MAP_ROOM_WIDTH > mapY + MAP_WIDTH)) {
                gc.drawImage(
                        ImageLoader.get().getImage(elem.getValue()),
                        this.convertViewX(xPos), 
                        this.convertViewY(yPos), 
                        roomTrueXLenght, 
                        roomTrueYLenght);
            }
        }

        temp.clear();
    }

    private void recursiveExplore(final MyRoom currRoom, final Direction dir, final int x, final int y) {
        //check the presence of the same room in the temp map (basic loop avoidance)
        for (Pair<Integer, Integer> elem : temp.keySet()) {
            if (elem.equals(new Pair<Integer, Integer>(x, y))) {
                return;
            }
        }
        //assign a different color to a room based on differen parameters
        if (currRoom.equals(world.getCurrentRoom())) {
            temp.put(new Pair<Integer, Integer>(x, y), "selectedroom.png");
        } else {
            temp.put(new Pair<Integer, Integer>(x, y), "room.png");
        }
        //recursion (prevent entering the room of origin, optimization); rooms with a single door are also ignored.
        for (Direction elem : currRoom.getDoors()) {
            if (elem != dir) {
                switch (elem) {
                case UP:
                    recursiveExplore(world.getAllRooms().get(currRoom.getConnection(Direction.UP)), Direction.DOWN, x, y - 1);
                    break;
                case DOWN:
                    recursiveExplore(world.getAllRooms().get(currRoom.getConnection(Direction.DOWN)), Direction.UP, x, y + 1);
                    break;
                case LEFT:
                    recursiveExplore(world.getAllRooms().get(currRoom.getConnection(Direction.LEFT)), Direction.RIGHT, x - 1, y);
                    break;
                case RIGHT:
                    recursiveExplore(world.getAllRooms().get(currRoom.getConnection(Direction.RIGHT)), Direction.LEFT, x + 1, y);
                    break; 
                default:
                    break;
                }
            }
        }
    }

    private double convertModelX(final double value) {
        return (gc.getCanvas().getWidth() / modelWidth) * value;
    }

    private double convertModelY(final double value) {
        return (gc.getCanvas().getHeight() / modelHeight) * value;
    }

    private double convertViewX(final double value) {
        return this.gc.getCanvas().getWidth() / CANVAS_STD_WIDTH * value;
    }

    private double convertViewY(final double value) {
        return this.gc.getCanvas().getHeight() / CANVAS_STD_HEIGHT * value;
    }
    /**
     * Provides the model room dimensions to scale objects properly.
     * 
     * @param width
     *          the width of a model room
     * @param height
     *          the height of a model room
     */
    public static void setModelSizes(final double width, final double height) {
        modelWidth = width;
        modelHeight = height;
    }
    
    private enum roomType {
        visited, unvisited, current;
    }
}
