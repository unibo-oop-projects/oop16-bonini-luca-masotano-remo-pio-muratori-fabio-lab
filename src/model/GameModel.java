package model;

import java.util.Collection;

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
        if(!checkBoundaryCollision(p)){
            p.setInputs(pmove);
            p.move();
        }
    }

    public Player getPlayer() {
        return p;
    }

    public Map getMap() {
        return m;
    }

    private boolean checkBoundaryCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        // North
        if (c.getY() + c.getRadius() >= room.getHeight()) {
            return true;
        } else if (c.getY() - c.getRadius() <= room.getY()) {
            return true;
        } else if (c.getX() + c.getRadius() >= room.getWidth()) {
            return true;
        } else if (c.getX() - c.getRadius() <= room.getX()) {
            return true;
        }
        return false;
    }

}
