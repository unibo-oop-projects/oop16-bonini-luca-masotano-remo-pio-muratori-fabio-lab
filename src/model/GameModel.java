package model;

import java.util.ArrayList;
import java.util.Collection;

import model.Player.Direction;

/**
 * 
 * Contains all the model entities and performs all the needed operation.
 *
 */
public class GameModel {

    private Map m;
    private Player p;
    private Collection<Player.Direction> pmove;

    public GameModel() {
        m = new Map();
        p = new Player(new HitboxCircle(30, 30, 10), 5, 20, 100);
    }

    public void update(Collection<Player.Direction> pmove, boolean playerShoot) {
        final Collection<Player.Direction> d = checkBoundaryCollision(p);
        if (d.isEmpty()) {
            p.setInputs(d);
            p.move();
        }
    }

    public Player getPlayer() {
        return p;
    }

    public Map getMap() {
        return m;
    }

    private Collection<Player.Direction> checkBoundaryCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        final Collection<Player.Direction> d = new ArrayList();
        // North
        if (c.getY() + c.getRadius() >= room.getHeight()) {
            d.add(Direction.UP);
        } else if (c.getY() - c.getRadius() <= room.getY()) {
            d.add(Direction.DOWN);
        } else if (c.getX() + c.getRadius() >= room.getWidth()) {
            d.add(Direction.RIGHT);
        } else if (c.getX() - c.getRadius() <= room.getX()) {
            d.add(Direction.LEFT);
        }
        return d;
    }

}
