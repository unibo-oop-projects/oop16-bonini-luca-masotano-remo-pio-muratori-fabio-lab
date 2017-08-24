package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

/**
 * 
 * Represents the player.
 *
 */
public class Player extends Character {

    private Collection<Direction> moveDirection;
    private double angle;
    private Optional<Direction> shootDirection;
    private int limitRateOfFire;

    /**
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final double steps, final double damage, final double life,
            final int rateOfFire) {
        super();
        // moveDirection = new ArrayList<Direction>();
        this.angle = 0;
        super.setHitbox(h);
        super.setSteps(steps);
        super.setLife(life);
        super.setContactDamage(damage);
        super.setRateOfFire(rateOfFire);
        this.limitRateOfFire = 1;
    }

    @Override
    public Collection<Bullet> shoot() {
        Collection<Bullet> cb = new ArrayList();
        this.limitRateOfFire = this.limitRateOfFire <= 0 ? this.limitRateOfFire : this.limitRateOfFire - 1;

        if (this.limitRateOfFire == 0) {

            final HitboxCircle c = new HitboxCircle(super.getHitbox().getX(), super.getHitbox().getY(), 10);
            if (shootDirection.isPresent()) {
                this.limitRateOfFire = super.getRateOfFire();
                if (shootDirection.get().equals(Direction.RIGHT)) {
                    cb.add(new Bullet(c, 8, 90, 1));
                }
                if (shootDirection.get().equals(Direction.LEFT)) {
                    cb.add(new Bullet(c, 8, 270, 1));
                }
                if (shootDirection.get().equals(Direction.UP)) {
                    cb.add(new Bullet(c, 8, 0, 1));
                }
                if (shootDirection.get().equals(Direction.DOWN)) {
                    cb.add(new Bullet(c, 8, 180, 1));
                }
            }
        }

        return cb;
    }

    /* Aggiungere Considere that RIGHT and LEFT can be pressed together. */
    @Override
    public void move() {
        if (!moveDirection.isEmpty() && moveDirection.size() != 4) {
            double x = 0;
            double y = 0;
            if (moveDirection.contains(Direction.RIGHT)) {
                x += 1;
            }
            if (moveDirection.contains(Direction.LEFT)) {
                x -= 1;
            }
            if (moveDirection.contains(Direction.UP)) {
                y -= 1;
            }
            if (moveDirection.contains(Direction.DOWN)) {
                y += 1;
            }

            angle = Math.toDegrees(Math.atan2(x, -y));

            final double stepsx = super.getSteps() * Math.sin(angle * Math.PI / 180);
            final double stepsy = -super.getSteps() * Math.cos(angle * Math.PI / 180);

            super.getHitbox().changePosition(super.getHitbox().getX() + stepsx, super.getHitbox().getY() + stepsy);
        }
    }

    public void setInputs(Collection<Direction> c, Optional<Direction> shoot) {
        this.moveDirection = c;
        this.shootDirection = shoot;
    }
}
