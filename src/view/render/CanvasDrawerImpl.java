package view.render;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

import controller.ModelWrapper;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import model.Direction;
import model.Map;
import model.MyRoom;
import util.Pair;

/**
 * An implementation of the interface CanvasDrawer.
 */
public final class CanvasDrawerImpl implements CanvasDrawer {

    private static final int STROKE_WIDTH = 4;

    private static final int PLAYER_LIFE_STROKE = 2;
    private static final int PLAYER_LIFE_WIDTH = 40;
    /*
    private static final int PLAYER_LIFE_X = 10;
    private static final int PLAYER_LIFE_Y = 10;
     */
    private static final double MAP_X = 640.0;
    private static final double MAP_Y = 10.0;
    private static final double MAP_WIDTH = 150.0;
    private static final double MAP_HEIGHT = 150.0;
    private static final double MAP_ROOM_WIDTH = 20;

    private GraphicsContext gc;

    private static double modelWidth;
    private static double modelHeight;
    private Map world;
    private java.util.Map<Pair<Integer, Integer>, Color> temp = new HashMap<>();
    private Collection<ModelWrapper> staticCollection;
    private Collection<ModelWrapper> dynamicCollection;
    private int playerLife;

    /**
     * Constructor of the class CanvasDrawerImpl.
     * 
     * @param roomCanvas
     *          the main Canvas used in the game scene
     */
    public CanvasDrawerImpl(final Canvas roomCanvas) {
        this.gc = roomCanvas.getGraphicsContext2D();
    }

    @Override
    public void draw() {
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());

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

    private void recursiveExplore(final MyRoom currRoom, final Direction dir, final int x, final int y) {
        //check the presence of the same room in the temp map (basic loop avoidance)
        for (Pair<Integer, Integer> elem : temp.keySet()) {
            if (elem.equals(new Pair<Integer, Integer>(x, y))) {
                return;
            }
        }
        //assign a different color to a room based on differen parameters
        if (currRoom.equals(world.getCurrentRoom())) {
            temp.put(new Pair<Integer, Integer>(x, y), Color.YELLOW);
        } else if  (currRoom.getEnemies().size() == 0) {
            temp.put(new Pair<Integer, Integer>(x, y), Color.GREEN);
        } else {
            temp.put(new Pair<Integer, Integer>(x, y), Color.RED);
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

    private void drawStaticRoomContents() {
        for (final ModelWrapper elem : staticCollection) {
            gc.setFill(elem.getSprite());
            gc.fillRect(
                    this.convertModelX(elem.getX()), 
                    this.convertModelY(elem.getY()), 
                    this.convertModelX(elem.getWidth()), 
                    this.convertModelY(elem.getHeight()));
        }
    }

    private void drawDynamicRoomContents() {
        gc.setLineWidth(STROKE_WIDTH);
        for (final ModelWrapper elem : dynamicCollection) {
            gc.setStroke(elem.getSprite());
            gc.strokeOval(
                    this.convertModelX((elem.getX() - elem.getWidth() / 2)), 
                    this.convertModelY((elem.getY() - elem.getHeight() / 2)), 
                    this.convertModelX(elem.getWidth()), 
                    this.convertModelY(elem.getHeight()));
        }
    }

    private void drawPlayerLife() {
        for (int i = 0; i < playerLife; i++) {
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(PLAYER_LIFE_STROKE);
            gc.strokeOval(
                    this.convertViewX(10  + (PLAYER_LIFE_WIDTH / 2 + 10) * i), 
                    this.convertViewY(10), 
                    this.convertViewX(PLAYER_LIFE_WIDTH / 2), 
                    this.convertViewY(PLAYER_LIFE_WIDTH / 2));
            gc.setFill(Color.RED);
            gc.fillOval(
                    this.convertViewX(10  + (PLAYER_LIFE_WIDTH / 2 + 10) * i),
                    this.convertViewY(10),
                    this.convertViewX(PLAYER_LIFE_WIDTH / 2),
                    this.convertViewY(PLAYER_LIFE_WIDTH / 2));
        }
    }

    private void drawMap() {
        recursiveExplore(world.getCurrentRoom(), null, 0, 0);

        gc.setFill(Color.rgb(50, 50, 50, 0.5));
        gc.fillRect(
                this.convertViewX(MAP_X), 
                this.convertViewY(MAP_Y), 
                this.convertViewX(MAP_WIDTH), 
                this.convertViewY(MAP_HEIGHT));

        for (Entry<Pair<Integer, Integer>, Color> elem : temp.entrySet()) {
            gc.setFill(elem.getValue());
            gc.fillRect(
                    this.convertViewX(elem.getKey().getX() * MAP_ROOM_WIDTH + MAP_X + MAP_WIDTH / 2 - MAP_ROOM_WIDTH / 2 + 2),
                    this.convertViewY(elem.getKey().getY() * MAP_ROOM_WIDTH + MAP_Y + MAP_HEIGHT / 2 - MAP_ROOM_WIDTH / 2 + 2), 
                    this.convertViewX(MAP_ROOM_WIDTH - 4),
                    this.convertViewY(MAP_ROOM_WIDTH - 4));
        }

        temp.clear();
    }

    private double convertModelX(final double value) {
        return (gc.getCanvas().getWidth() / modelWidth) * value;
    }

    private double convertModelY(final double value) {
        return (gc.getCanvas().getHeight() / modelHeight) * value;
    }

    private double convertViewX(final double value) {
        return value * this.gc.getCanvas().getWidth() / 800;
    }

    private double convertViewY(final double value) {
        return value * this.gc.getCanvas().getHeight() / 450;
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
}
