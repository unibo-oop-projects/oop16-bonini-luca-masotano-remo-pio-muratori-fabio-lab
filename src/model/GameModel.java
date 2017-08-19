package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.sun.media.jfxmedia.events.PlayerStateListener;

import model.Player.Direction;
import model.StandardRoom.CardinalDirection;

/**
 * 
 * Contains all the model entities and performs all the needed operation.
 *
 */
public class GameModel {

    private Map m;
    private Player p;
    private Collection<Bullet> bullets;
    private boolean doorCollision;

    public GameModel() {
        m = new Map();
        p = new Player(new HitboxCircle(100, 100, 30), 5, 20, 100);
        bullets = new ArrayList<>();
        doorCollision = false;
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
        bullets.removeAll(
                bullets.stream().filter(t -> !this.checkBoundaryCollision(t).isEmpty()).collect(Collectors.toList()));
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

    private boolean checkInside(final MovableEntity a, HitboxRectangle b) {

        return a.getHitbox().getX() >= b.getX() && a.getHitbox().getX() <= b.getX() + b.getWidth()
                && a.getHitbox().getY() >= b.getY() && a.getHitbox().getY() <= b.getY() + b.getHeight();

    }

    private Collection<Player.Direction> checkBoundaryCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        final Collection<Player.Direction> d = new ArrayList<>();
        final List<StandardRoom.CardinalDirection> doors = m.getCurrentRoom().getDoors();

        // North, restituire una collection contenente le direzione in cui NON
        // posso andare
        if (!checkInside(a, room)) {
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
        }

        if (doors.contains(CardinalDirection.NORTH) && checkInside(a, StandardRoom.getDoor(CardinalDirection.NORTH))) {
            d.remove(Direction.UP);
            changeRoom(CardinalDirection.NORTH);
        }
        if (doors.contains(CardinalDirection.SOUTH) && checkInside(a, StandardRoom.getDoor(CardinalDirection.SOUTH))) {
            d.remove(Direction.DOWN);
            changeRoom(CardinalDirection.SOUTH);
        }
        if (doors.contains(CardinalDirection.WEST) && checkInside(a, StandardRoom.getDoor(CardinalDirection.WEST))) {
            d.remove(Direction.LEFT);
            changeRoom(CardinalDirection.WEST);
        }
        if (doors.contains(CardinalDirection.EAST) && checkInside(a, StandardRoom.getDoor(CardinalDirection.EAST))) {
            d.remove(Direction.RIGHT);
            changeRoom(CardinalDirection.EAST);
        }
        return d;
    }

    private void changeRoom(final CardinalDirection cd) {
        m.changeRoomByDoor(cd);
        p.getHitbox().changePosition(100, 100);
    }

    /*
     * private Collection<Player.Direction> checkBoundaryCollision(final
     * MovableEntity a) { final HitboxCircle c = a.getHitbox(); final
     * HitboxRectangle room = StandardRoom.getRoomSpace(); final
     * Collection<Player.Direction> d = new ArrayList<>();
     * List<StandardRoom.CardinalDirection> doors =
     * m.getCurrentRoom().getDoors();
     * 
     * doors.forEach(t -> { if(c.getY() + c.getRadius()) });
     * 
     * // North, restituire una collection contenente le direzione in cui NON //
     * posso andare if (c.getY() + c.getRadius() >= room.getHeight() &&
     * doors.contains(CardinalDirection.NORTH) && c.getX() >=
     * StandardRoom.getDoor(CardinalDirection.NORTH).getX() && c.getX() <=
     * StandardRoom.getDoor(CardinalDirection.NORTH).getWidth()) {
     * d.add(Direction.DOWN); }
     * 
     * if (c.getY() - c.getRadius() <= room.getY() &&
     * doors.contains(CardinalDirection.SOUTH) && c.getX() >=
     * StandardRoom.getDoor(CardinalDirection.SOUTH).getX() && c.getX() <=
     * StandardRoom.getDoor(CardinalDirection.SOUTH).getWidth()) {
     * d.add(Direction.UP); }
     * 
     * if (c.getX() + c.getRadius() >= room.getWidth() &&
     * doors.contains(CardinalDirection.EAST) && c.getY() >=
     * StandardRoom.getDoor(CardinalDirection.SOUTH).getY() && c.getX() <=
     * StandardRoom.getDoor(CardinalDirection.SOUTH).getWidth()) {
     * d.add(Direction.RIGHT); }
     * 
     * if (c.getX() - c.getRadius() <= room.getX()) { d.add(Direction.LEFT); }
     * return d; }
     */

}
