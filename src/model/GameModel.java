package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.sun.media.jfxmedia.events.PlayerStateListener;

/**
 * 
 * Contains all the model entities and performs all the needed operation.
 *
 */
public final class GameModel {

    private Map m;
    private Player p;
    private Collection<Bullet> bullets;
    private boolean doorCollision;
    private static final GameModel GM = new GameModel();

    private GameModel() {
        reset();
    }

    public void update(Collection<Direction> pmove, Collection<Direction> playerShoot) {
        final Collection<Direction> d = checkBoundaryCollision(p);
        d.removeAll(checkDoorCollision(p));
        Optional<Direction> o = Optional.empty();
        if (!d.isEmpty()) {
            pmove.removeAll(d);
        }
        if (playerShoot.iterator().hasNext()) {
            o = Optional.of(playerShoot.iterator().next());
        }
        p.setInputs(pmove, o);
        if (!pmove.isEmpty()) {
            p.move();
        }
        bullets.removeAll(
                bullets.stream().filter(t -> !this.checkBoundaryCollision(t).isEmpty()).collect(Collectors.toList()));
        bullets.addAll(p.shoot());
        m.getCurrentRoom().getEnemies().forEach(t -> bullets.addAll(t.shoot()));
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

    public static GameModel getGameModel() {
        return GM;
    }

    public boolean roomChanged() {
        final boolean result = doorCollision;
        doorCollision = false;
        return result;
    }

    public void reset() {
        m = new Map();
        p = new Player(new HitboxCircle(100, 100, 30), 5, 20, 100);
        bullets = new ArrayList<>();
        doorCollision = false;
    }

    private boolean checkInside(final MovableEntity a, HitboxRectangle b) {

        return a.getHitbox().getX() >= b.getX() && a.getHitbox().getX() <= b.getX() + b.getWidth()
                && a.getHitbox().getY() >= b.getY() && a.getHitbox().getY() <= b.getY() + b.getHeight();

    }

    private Collection<Direction> checkDoorCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final Collection<Direction> d = new ArrayList<>();
        final List<Direction> doors = m.getCurrentRoom().getDoors();

        if (doors.contains(Direction.UP) && checkInside(a, StandardRoom.getDoor(Direction.UP))) {
            d.add(Direction.UP);
            changeRoom(Direction.UP);
        }
        if (doors.contains(Direction.DOWN) && checkInside(a, StandardRoom.getDoor(Direction.DOWN))) {
            d.add(Direction.DOWN);
            changeRoom(Direction.DOWN);
        }
        if (doors.contains(Direction.LEFT) && checkInside(a, StandardRoom.getDoor(Direction.LEFT))) {
            d.add(Direction.LEFT);
            changeRoom(Direction.LEFT);
        }
        if (doors.contains(Direction.RIGHT) && checkInside(a, StandardRoom.getDoor(Direction.RIGHT))) {
            d.add(Direction.RIGHT);
            changeRoom(Direction.RIGHT);
        }
        return d;
    }

    private Collection<Direction> checkBoundaryCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        final Collection<Direction> d = new ArrayList<>();
        final List<Direction> doors = m.getCurrentRoom().getDoors();

        // North, restituire una collection contenente le direzione in cui NON
        // posso andare
        if (!checkInside(a, room)) {
            if (c.getY() >= room.getHeight()) {
                d.add(Direction.DOWN);
            }

            if (c.getY() <= room.getY()) {
                d.add(Direction.UP);
            }

            if (c.getX() >= room.getWidth()) {
                d.add(Direction.RIGHT);
            }

            if (c.getX() <= room.getX()) {
                d.add(Direction.LEFT);
            }
        }

        return d;
    }

    private void changeRoom(final Direction cd) {
        m.changeRoomByDoor(cd);
        p.getHitbox().changePosition(100, 100);
        doorCollision = true;
        bullets.clear();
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
