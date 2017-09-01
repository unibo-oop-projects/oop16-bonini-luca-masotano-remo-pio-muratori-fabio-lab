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
    private static final int LIFE_STROKE_WIDTH = 2;
    private static final int MAP_ROOM_WIDTH = 20;
    private static final int PLAYER_LIFE_RADIOUS = 40;

    private double scale;
    private GraphicsContext gc;
    private GraphicsContext gc2;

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
     * @param mapCanvas
     *          the map Canvas used in the game scene
     */
    public CanvasDrawerImpl(final Canvas roomCanvas, final Canvas mapCanvas) {
        this.gc = roomCanvas.getGraphicsContext2D();
        this.gc2 = mapCanvas.getGraphicsContext2D();
    }

    @Override
    public void draw() {
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        gc2.clearRect(0, 0, gc2.getCanvas().getWidth(), gc2.getCanvas().getHeight());

        this.drawStaticRoomContents();
        this.drawDynamicRoomContents();
        this.drawPlayerLife();
        this.drawMap();
    }

    @Override
    public void setGraphicsContext(final Canvas roomCanvas, final Canvas mapCanvas) {
        this.gc = roomCanvas.getGraphicsContext2D();
        this.gc2 = mapCanvas.getGraphicsContext2D();
    } 

    @Override
    public void setScale(final double width, final double height) {
        this.scale = gc.getCanvas().getWidth() / width;
    }

    private void drawDynamicRoomContents() {
        gc.setLineWidth(STROKE_WIDTH);
        for (final ModelWrapper elem : dynamicCollection) {
            gc.setStroke(elem.getSprite());
            gc.strokeOval(
                    (elem.getX() - elem.getWidth() / 2) * scale, 
                    (elem.getY() - elem.getHeight() / 2) * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
    }

    private void drawPlayerLife() {
        for (int i = 0; i < playerLife; i++) {
            gc.setStroke(Color.BLACK);
            gc.setLineWidth(LIFE_STROKE_WIDTH);
            gc.strokeOval(10  + (PLAYER_LIFE_RADIOUS / 2 + 10) * i, 10, PLAYER_LIFE_RADIOUS / 2, PLAYER_LIFE_RADIOUS / 2);
            gc.setFill(Color.RED);
            gc.fillOval(10  + (PLAYER_LIFE_RADIOUS / 2 + 10) * i, 10, PLAYER_LIFE_RADIOUS / 2, PLAYER_LIFE_RADIOUS / 2);
        }
    }

    private void drawMap() {
        double xof = gc2.getCanvas().getWidth() / 2 - MAP_ROOM_WIDTH / 2;
        double yof = gc2.getCanvas().getHeight() / 2 - MAP_ROOM_WIDTH / 2;

        recursiveExplore(world.getCurrentRoom(), null, 0, 0);

        gc2.setFill(Color.rgb(50, 50, 50, 0.5));
        gc2.fillRect(0, 0, gc2.getCanvas().getWidth(), gc2.getCanvas().getHeight());

        for (Entry<Pair<Integer, Integer>, Color> elem : temp.entrySet()) {
            gc2.setFill(elem.getValue());
            gc2.fillRect(elem.getKey().getX() * MAP_ROOM_WIDTH + xof + 2, elem.getKey().getY() * MAP_ROOM_WIDTH + yof + 2, MAP_ROOM_WIDTH - 4, MAP_ROOM_WIDTH - 4);
        }

        temp.clear();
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
                    elem.getX() * scale, 
                    elem.getY() * scale, 
                    elem.getWidth() * scale, 
                    elem.getHeight() * scale);
        }
    }
}
