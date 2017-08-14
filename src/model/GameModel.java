package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;

import com.sun.media.jfxmedia.events.PlayerStateListener;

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
    private Collection<Bullet> bullets;

    public GameModel() {
        m = new Map();
        p = new Player(new HitboxCircle(100, 100, 30), 5, 20, 100);
        bullets = new ArrayList<>();
    }

    public void update(Collection<Player.Direction> pmove, Optional<Direction> playerShoot) {
        final Collection<Player.Direction> d = checkBoundaryCollision(p, pmove);
        p.setInputs(d, playerShoot);
        if (!d.isEmpty()) {
            p.move();
        }
        bullets.addAll(p.shoot());
        bullets.forEach(b -> b.update());
    }

    public Player getPlayer() {
        return p;
    }
    
    public Collection<Bullet> getBullets() {
        return bullets;
    }

    public Map getMap() {
        return m;
    }

    private Collection<Player.Direction> checkBoundaryCollision(final MovableEntity a, final Collection<Player.Direction> move) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        final Collection<Player.Direction> d = new ArrayList();
        // North
        if (c.getY() + c.getRadius() < room.getHeight()) {
            if(move.contains(Direction.UP)){
                d.add(Direction.UP);
            }
        }
        if (c.getY() - c.getRadius() > room.getY()) {
            if(move.contains(Direction.DOWN)){
                d.add(Direction.DOWN);
            }
        }
        if (c.getX() + c.getRadius() < room.getWidth()) {
            if(move.contains(Direction.RIGHT)){
                d.add(Direction.RIGHT);
            }
        }
        if (c.getX() - c.getRadius() > room.getX()) {
            if(move.contains(Direction.LEFT)){
                d.add(Direction.LEFT);
            }
        }
        return d;
    }

}
