package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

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
    private Collection<Bullet> bullets;

    public GameModel() {
        m = new Map();
        p = new Player(new HitboxCircle(100, 100, 30), 5, 20, 100);
        bullets = new ArrayList<>();
    }

    public void update(Collection<Player.Direction> pmove, Optional<Direction> playerShoot) {
        final Collection<Player.Direction> d = checkBoundaryCollision(p);
        if (!d.isEmpty()) {
            pmove.removeAll(d);
        }
        p.setInputs(pmove, playerShoot);
        if (!pmove.isEmpty()) {
            p.move();
        }
        bullets.removeAll(bullets.stream().filter(t -> !this.checkBoundaryCollision(t).isEmpty()).collect(Collectors.toList()));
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

    private Collection<Player.Direction> checkBoundaryCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        final Collection<Player.Direction> d = new ArrayList();

        // North, restituire una collection contenente le direzione in cui NON
        // posso andare
        if (c.getY() + c.getRadius() >= room.getHeight()) {
            d.add(Direction.DOWN);
        }

        if (c.getY() - c.getRadius() <= room.getY()) {
            d.add(Direction.UP);
        }

        if (c.getX() + c.getRadius() >= room.getWidth()) {
            d.add(Direction.RIGHT);
        }

        if (c.getX() - c.getRadius() <= room.getX()) {
            d.add(Direction.LEFT);
        }
        return d;
    }

}
