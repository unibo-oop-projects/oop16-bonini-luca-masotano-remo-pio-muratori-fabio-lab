package model;

public class Bullet extends MovableEntity {
    
    private double angle;
    MovementStrategy ms = new BulletMovement();

    public Bullet(final HitboxCircle h, final double steps, final double angle) {
        super.setHitbox(h);
        super.setSteps(steps);
        this.angle = angle;
    }

    @Override
    public void move() {
        ms.movement(super.getHitbox(), super.getSteps(), this.angle);
    }
}
