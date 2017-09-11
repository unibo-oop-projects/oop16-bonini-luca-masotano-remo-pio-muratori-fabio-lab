package model.entities;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;

import model.Direction;
import model.hitbox.HitboxCircle;
import model.strategies.BulletMovement;

/**
 * 
 * Represents the player.
 *
 */
public class Player extends Character {

    /**
     * 
     */
    private static final long serialVersionUID = 1228468980197930438L;
    private Collection<Direction> moveDirection;
    private double angle;
    private Collection<Direction> shootDirection;
    private double rateOfFire;
    private double limitRateOfFire;

    /**
     * 
     * @param h
     *            The hitbox of this player.
     * @param steps
     *            Number of "steps" performed during a movement.
     */
    public Player(final HitboxCircle h, final double steps, final double damage, final double life,
            final int rateOfFire, final int knockbackDelay) {
        super();
        moveDirection = new ArrayList<Direction>();
        shootDirection = new ArrayList<Direction>();
        this.angle = 0;
        super.setHitbox(h);
        super.setSteps(steps);
        super.setLife(life);
        super.setContactDamage(damage);
        super.setKnockbackDelay(knockbackDelay);
        this.rateOfFire = rateOfFire;
        this.limitRateOfFire = 1;
    }

    @Override
    public Collection<Bullet> shoot(final double delta) {
        final Collection<Bullet> cb = new ArrayList<>();

        if (this.limitRateOfFire <= 0) {

            final HitboxCircle c = new HitboxCircle(super.getHitbox().getX(), super.getHitbox().getY(), 10);
            int angle = 0;
            if (!shootDirection.isEmpty()) {
                this.limitRateOfFire = rateOfFire;
                if (shootDirection.contains(Direction.RIGHT)) {
                    angle = 90;
                }
                if (shootDirection.contains(Direction.LEFT)) {
                    angle = 270;
                }
                if (shootDirection.contains(Direction.UP)) {
                    angle = 0;
                }
                if (shootDirection.contains(Direction.DOWN)) {
                    angle = 180;
                }
                cb.add(new Bullet(c, 8, 1, new BulletMovement(angle), 700));
            }

        } else {
            this.limitRateOfFire -= delta;
        }

        return cb;
    }

    @Override
    public void move(final double delta) {
        double x = 0;
        double y = 0;
        if (super.getKnockbackDelay() > 0) {
            super.decrementKnockbackDelay(delta);
        }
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

        if (x != 0 || y != 0) {
            angle = Math.toDegrees(Math.atan2(x, -y));

            final double stepsx = super.getSteps() * delta * Math.sin(angle * Math.PI / 180);
            final double stepsy = -super.getSteps() * delta * Math.cos(angle * Math.PI / 180);

            super.getHitbox().changePosition(super.getHitbox().getX() + stepsx, super.getHitbox().getY() + stepsy);
        }
    }

    public void setInputs(Collection<Direction> c, Collection<Direction> shoot) {
        this.moveDirection = c;
        this.shootDirection = shoot;
    }
}
