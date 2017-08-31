package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 
 * Contains all the model entities and performs all the needed operation.
 *
 */
public final class GameModel implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = 4683524972145592356L;
    private Map m;
    private Player p;
    private Collection<Bullet> bulletsEnemy;
    private Collection<Bullet> bulletsPlayer;
    private boolean doorCollision;
    private boolean gameOver;
    private static final GameModel GM = new GameModel();

    private GameModel() {
        // reset();
    }

    /**
     * Reset the entire game with all its variables.
     */
    public void reset() {
        m = new Map();
        p = new Player(new HitboxCircle(100, 100, 30), 10, 0, 3, 5);
        bulletsEnemy = new ArrayList<>();
        bulletsPlayer = new ArrayList<>();
        doorCollision = true;
        gameOver = false;
    }

    /**
     * 
     * @param pmove
     *            Represents the direction where the player have to move.
     * @param playerShoot
     *            Represents the direction where the player have to shoot.
     * @param delta
     *            The delta of time.
     */
    public void update(final Collection<Direction> pmove, final Collection<Direction> playerShoot, final double delta) {
        //final Collection<Direction> dc = checkDoorCollision(p);
        final Collection<Direction> d = new ArrayList<>();
        m.getCurrentRoom().getEnemies().forEach(t -> {
            d.addAll(this.entityCollision(t, p));
        });
        pmove.removeAll(d);
        p.setInputs(pmove, playerShoot);
        p.move();

        checkDoorCollision(p);
        checkBoundaryCollision(p);
        //d.removeAll(dc);

        this.update(bulletsPlayer);
        this.shoot(bulletsPlayer, p);
        this.update(bulletsEnemy);
        m.getCurrentRoom().getEnemies().forEach(t -> this.shoot(bulletsEnemy, t));

        /* Removing bullets that have collided with other bullets */
        /*
         * bulletsPlayer.removeAll(bulletsPlayer.stream().filter(t -> { final
         * Collection<Bullet> cb = new ArrayList<>();
         * cb.addAll(bulletsEnemy.stream().filter(t2 -> this.entityCollision(t,
         * t2)).collect(Collectors.toList())); bulletsEnemy.removeAll(cb);
         * return !cb.isEmpty(); }).collect(Collectors.toList()));
         */

        bulletsPlayer
                .removeAll(bulletsPlayer.stream().filter(t -> m.getCurrentRoom().getEnemies().stream().anyMatch(t2 -> {
                    if (!this.entityCollision(t, t2).isEmpty()) {
                        t2.takeDamage(t.getContactDamage());
                        return true;
                    }
                    return false;
                })).collect(Collectors.toList()));
        bulletsEnemy.removeAll(bulletsEnemy.stream().filter(t -> {
            if (!this.entityCollision(p, t).isEmpty()) {
                p.takeDamage(t.getContactDamage());
                return true;
            }
            return false;
        }).collect(Collectors.toList()));

        m.getCurrentRoom().getEnemies().forEach(t -> {
            if (!this.entityCollision(t, p).isEmpty()) {
                p.takeDamage(t.getContactDamage());
            }

        });

        m.getCurrentRoom().getEnemies().removeAll(
                m.getCurrentRoom().getEnemies().stream().filter(t -> t.getLife() <= 0).collect(Collectors.toList()));
        /*
         * if (p.getLife() <= 0) { gameOver = true; }
         */
    }

    private void shoot(final Collection<Bullet> bullets, final Character a) {
        bullets.addAll(a.shoot());
    }

    private void update(final Collection<Bullet> bullets) {
        bullets.removeAll(
                bullets.stream().filter(t -> this.checkBoundaryCollision(t)).collect(Collectors.toList()));
        bullets.forEach(b -> b.update());
    }

    /**
     * 
     * @return The instance of the player.
     */
    public Player getPlayer() {
        return p;
    }

    /**
     * 
     * @return The collection of bullets shot by entities.
     */
    public Collection<Bullet> getBullets() {
        final Collection<Bullet> cb = new ArrayList<>();
        cb.addAll(bulletsEnemy);
        cb.addAll(bulletsPlayer);
        return cb;
    }

    /**
     * 
     * @return The map of the game.
     */
    public Map getMap() {
        return m;
    }

    /**
     * 
     * @return The instance of this class.
     */
    public static GameModel getGameModel() {
        return GM;
    }

    /**
     * 
     * @return True if the player has changed room, false otherwise.
     */
    public boolean roomChanged() {
        final boolean result = doorCollision;
        doorCollision = false;
        return result;
    }

    /**
     * 
     * @return True if the game is over, false otherwise.
     */
    public boolean isGameOver() {
        return gameOver;
    }

    private void changeRoom(final Direction cd) {
        final Hitbox h = StandardRoom.getExitCoordinate(cd);
        m.changeRoomByDoor(cd);
        p.getHitbox().changePosition(h.getX(), h.getY());
        doorCollision = true;
        bulletsEnemy.clear();
        bulletsPlayer.clear();
    }

    private Collection<Direction> entityCollision(final MovableEntity a, final MovableEntity b) {
        HitboxCircle c1 = a.getHitbox();
        HitboxCircle c2 = b.getHitbox();
        Collection<Direction> c = new ArrayList<>();

        double dx = c2.getX() - c1.getX();
        double dy = c2.getY() - c1.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < c1.getRadius() + c2.getRadius()) {
            double angle = Math.toDegrees(Math.atan2(c2.getX() - c1.getX(), -(c2.getY() - c1.getY())));
            if (angle == 0) {
                c.add(Direction.DOWN);
            } else if (angle > 0 && angle < 90) {
                c.add(Direction.DOWN);
                c.add(Direction.LEFT);
            } else if (angle == 90) {
                c.add(Direction.LEFT);
            } else if (angle > 90 && angle < 180) {
                c.add(Direction.UP);
                c.add(Direction.LEFT);
            } else if (angle == 180) {
                c.add(Direction.UP);
            } else if (angle > -180 && angle < -90) {
                c.add(Direction.RIGHT);
                c.add(Direction.UP);
            } else if (angle == -90) {
                c.add(Direction.RIGHT);
            } else if (angle > -90 && angle < 0) {
                c.add(Direction.DOWN);
                c.add(Direction.RIGHT);
            }
        }
        return c;
    }

    /*private boolean checkPointInside(double x, double y, HitboxRectangle b) {

        return x >= b.getX() && x <= b.getX() + b.getWidth() && y >= b.getY() && y <= b.getY() + b.getHeight();

    }*/

    private boolean checkEntityInside(double x, double y, HitboxRectangle b) {

        return x >= b.getX() && x <= b.getX() + b.getWidth()
                && y >= b.getY() && y <= b.getY() + b.getHeight();

    }

    private Collection<Direction> checkDoorCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final Collection<Direction> d = new ArrayList<>();
        final List<Direction> doors = m.getCurrentRoom().getDoors();

        if (doors.contains(Direction.UP) && checkEntityInside(c.getX(), c.getY() - c.getRadius(), StandardRoom.getDoor(Direction.UP))) {
            //d.add(Direction.UP);
            changeRoom(Direction.UP);
        }
        if (doors.contains(Direction.DOWN) && checkEntityInside(c.getX(), c.getY() + c.getRadius(), StandardRoom.getDoor(Direction.DOWN))) {
            //d.add(Direction.DOWN);
            changeRoom(Direction.DOWN);
        }
        if (doors.contains(Direction.LEFT) && checkEntityInside(c.getX() - c.getRadius(), c.getY(), StandardRoom.getDoor(Direction.LEFT))) {
            //d.add(Direction.LEFT);
            changeRoom(Direction.LEFT);
        }
        if (doors.contains(Direction.RIGHT) && checkEntityInside(c.getX() + c.getRadius(), c.getY(), StandardRoom.getDoor(Direction.RIGHT))) {
            //d.add(Direction.RIGHT);
            changeRoom(Direction.RIGHT);
        }
        return d;
    }

    private boolean checkBoundaryCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        final Collection<Direction> d = new ArrayList<>();
        boolean result = false;

        // North, restituire una collection contenente le direzione in cui NON
        // posso andare
        //if (!checkEntityInside(c.getX(), c.getY(), room)) {
            if (c.getY() + c.getRadius() >= room.getX() + room.getHeight()) {
                //d.add(Direction.DOWN);
                result = true;
                c.changePosition(c.getX(), room.getX() + room.getHeight() - c.getRadius());
            }

            if (c.getY() - c.getRadius() <= room.getY()) {
                //d.add(Direction.UP);
                result = true;
                c.changePosition(c.getX(), room.getY() + c.getRadius());
            }

            if (c.getX() + c.getRadius() >= room.getX() + room.getWidth()) {
                //d.add(Direction.RIGHT);
                result = true;
                c.changePosition(room.getX() + room.getWidth() - c.getRadius(), c.getY());
            }

            if (c.getX() - c.getRadius() <= room.getX()) {
                //d.add(Direction.LEFT);
                result = true;
                c.changePosition(room.getX() + c.getRadius(), c.getY());
            }
        //}

        return result;
    }
}
