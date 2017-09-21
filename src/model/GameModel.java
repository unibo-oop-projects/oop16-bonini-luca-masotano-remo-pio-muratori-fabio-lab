package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import model.ai.StandardAI;
import model.entities.Bullet;
import model.entities.BulletType;
import model.entities.Item;
import model.entities.ItemFactory;
import model.entities.MovableEntity;
import model.entities.Player;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;
import model.hitbox.HitboxRectangle;
import model.map.Map;
import model.map.StandardRoom;
import model.strategies.InputMovement;
import model.strategies.InputShoot;
import model.utils.Collisions;
import model.utils.ModelVariables;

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
    private final Map m;
    private final Player p;
    private final Collection<Bullet> bulletsEnemy;
    private final Collection<Bullet> bulletsPlayer;
    private final Collection<Bullet> deadBulletsPlayer;
    private final Collection<Bullet> deadBulletsEnemy;
    private boolean doorCollision;
    private boolean gameOver;
    private boolean godMode;

    /**
     * Constructor of the class GameModel. Initialize all the necessary
     * variables.
     * 
     * @param godMode
     *            True if the player cannot die, false vice versa.
     */
    public GameModel(final boolean godMode) {
        this.m = new Map();
        final HitboxRectangle space = StandardRoom.getRoomSpace();
        /*
         * this.p = new Player( new HitboxCircle(space.getX() + space.getWidth()
         * / 2, space.getY() + space.getHeight() / 2, 30), new StandardAI(new
         * InputMovement(), new InputShoot(15)), 10, 0, 10, 30);
         */
        this.p = new Player(
                new HitboxCircle(space.getX() + space.getWidth() / 2, space.getY() + space.getHeight() / 2, 30),
                new StandardAI(new InputMovement(), new InputShoot(15)), 6, 0, 10, 30, 15,
                BulletType.BULLET_PLAYER.getDamage(), BulletType.BULLET_PLAYER.getRange(),
                BulletType.BULLET_PLAYER.getSteps());
        this.bulletsEnemy = new ArrayList<>();
        this.bulletsPlayer = new ArrayList<>();
        this.deadBulletsEnemy = new ArrayList<>();
        this.deadBulletsPlayer = new ArrayList<>();
        this.doorCollision = true;
        this.gameOver = false;
        this.godMode = godMode;
        ModelVariables.updateAll(this.p.getHitbox(), null, null);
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
        final List<Direction> d = new ArrayList<>();

        /* Moving */
        m.getCurrentRoom().getEnemies().forEach(t -> {
            t.move(delta);
            if (!this.entityCollision(t, p).isEmpty()) {
                p.takeDamage(t.getCollisionDamage());
            }
            d.addAll(this.entityCollision(t, p));
        });

        pmove.removeAll(d);

        ModelVariables.updateInputs(pmove, playerShoot);
        // p.setInputs(pmove, playerShoot);
        p.move(delta);
        ModelVariables.updatePlayerPosition(p.getHitbox());

        /**/
        this.updateBullets(bulletsPlayer, delta);
        this.updateBullets(bulletsEnemy, delta);

        bulletsPlayer.addAll(p.shoot(delta));
        m.getCurrentRoom().getEnemies().forEach(t -> bulletsEnemy.addAll(t.shoot(delta)));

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
                        t2.takeDamage(t.getCollisionDamage());
                        return true;
                    }
                    return false;
                })).collect(Collectors.toList()));
        bulletsPlayer.removeAll(bulletsPlayer.stream().filter(t -> {
            if (t.isDead()) {
                deadBulletsPlayer.add(t);
                return true;
            }
            return false;
        }).collect(Collectors.toList()));

        bulletsEnemy.removeAll(bulletsEnemy.stream().filter(t -> {
            if (!this.entityCollision(p, t).isEmpty()) {
                p.takeDamage(t.getCollisionDamage());
                return true;
            }
            if (t.isDead()) {
                deadBulletsEnemy.add(t);
                return true;
            }
            return false;
        }).collect(Collectors.toList()));

        Collection<Item> c = new ArrayList<>();
        m.getCurrentRoom().getEnemies().removeAll(m.getCurrentRoom().getEnemies().stream().filter(t -> {
            if (t.getLife() <= 0) {
                Optional<Item> o = ItemFactory.randomItemDrop(t.getHitbox());
                if (!o.equals(Optional.empty())) {
                    c.add(o.get());
                }
                return true;
            } else {
                return false;
            }
        }).collect(Collectors.toList()));

        m.getCurrentRoom().addAllItems(c); // adding items

        m.getCurrentRoom().gestAllItems().removeAll(m.getCurrentRoom().gestAllItems().stream().filter(i -> {
            if (ItemCollisions(p.getHitbox(), i.getHitbox())) {
                p.pickUpItem(i);
                return true;
            }
            return false;
        }).collect(Collectors.toList()));

        if ((p.getLife() <= 0 && !this.godMode) || m.isBossDead()) {
            gameOver = true;
        }

        checkDoorCollision(p);
        Collisions.checkBoundaryCollision(p.getHitbox());
    }

    private void updateBullets(final Collection<Bullet> bullets, final double delta) {
        bullets.removeAll(bullets.stream().filter(t -> Collisions.checkBoundaryCollision(t.getHitbox()))
                .collect(Collectors.toList()));
        bullets.forEach(b -> b.move(delta));
    }

    private boolean ItemCollisions(HitboxCircle c, HitboxRectangle r) {
        double distX = Math.abs(c.getX() - r.getX() - r.getWidth() / 2);
        double distY = Math.abs(c.getY() - r.getY() - r.getHeight() / 2);

        if (distX > (r.getWidth() / 2 + c.getRadius())) {
            return false;
        }
        if (distY > (r.getWidth() / 2 + c.getRadius())) {
            return false;
        }

        if (distX <= (r.getWidth() / 2)) {
            return true;
        }
        if (distY <= (r.getHeight() / 2)) {
            return true;
        }

        double dx = distX - r.getWidth() / 2;
        double dy = distY - r.getHeight() / 2;
        return (dx * dx + dy * dy <= (c.getRadius() * c.getRadius()));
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
     * @return A collection of bullets out of their range.
     */
    public Collection<Bullet> getDeadBullets() {
        final Collection<Bullet> c = new ArrayList<>();
        c.addAll(deadBulletsEnemy);
        c.addAll(deadBulletsPlayer);
        deadBulletsEnemy.clear();
        deadBulletsPlayer.clear();
        return c;
    }

    /**
     * Clear all the bullets shot by entities.
     */
    public void clearBullets() {
        this.bulletsEnemy.clear();
        this.bulletsPlayer.clear();
    }

    /**
     * 
     * @return The collection of bullets shot by the player.
     */
    public Collection<Bullet> getPlayerBullets() {
        return this.bulletsPlayer;
    }

    /**
     * 
     * @return The collection of bullets shot by enemies.
     */
    public Collection<Bullet> getEnemiesBullets() {
        return this.bulletsEnemy;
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
        deadBulletsEnemy.clear();
        deadBulletsPlayer.clear();
    }

    private Collection<Direction> entityCollision(final MovableEntity a, final MovableEntity b) {
        final HitboxCircle c1 = a.getHitbox();
        final HitboxCircle c2 = b.getHitbox();
        final Collection<Direction> c = new ArrayList<>();

        final double dx = c2.getX() - c1.getX();
        final double dy = c2.getY() - c1.getY();
        final double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < c1.getRadius() + c2.getRadius()) {
            final double angle = Math.toDegrees(Math.atan2(c2.getX() - c1.getX(), -(c2.getY() - c1.getY())));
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

    private boolean checkEntityInside(final double x, final double y, final HitboxRectangle b) {

        return x >= b.getX() && x <= b.getX() + b.getWidth() && y >= b.getY() && y <= b.getY() + b.getHeight();

    }

    private Collection<Direction> checkDoorCollision(final MovableEntity a) {
        final HitboxCircle c = a.getHitbox();
        final Collection<Direction> d = new ArrayList<>();
        final List<Direction> doors = m.getCurrentRoom().getDoors();

        if (m.getCurrentRoom().getEnemies().size() <= 0 || this.godMode) {
            if (doors.contains(Direction.UP)
                    && checkEntityInside(c.getX(), c.getY() - c.getRadius(), StandardRoom.getDoor(Direction.UP))) {
                changeRoom(Direction.UP);
            }
            if (doors.contains(Direction.DOWN)
                    && checkEntityInside(c.getX(), c.getY() + c.getRadius(), StandardRoom.getDoor(Direction.DOWN))) {
                changeRoom(Direction.DOWN);
            }
            if (doors.contains(Direction.LEFT)
                    && checkEntityInside(c.getX() - c.getRadius(), c.getY(), StandardRoom.getDoor(Direction.LEFT))) {
                changeRoom(Direction.LEFT);
            }
            if (doors.contains(Direction.RIGHT)
                    && checkEntityInside(c.getX() + c.getRadius(), c.getY(), StandardRoom.getDoor(Direction.RIGHT))) {
                changeRoom(Direction.RIGHT);
            }
        }
        return d;
    }
}
