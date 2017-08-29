package model;

public class Bullet extends MovableEntity {
    
    /**
     * 
     */
    private static final long serialVersionUID = 1466705058995317346L;
    private double angle;
    private MovementStrategy ms = new BulletMovement();

    public Bullet(final HitboxCircle h, final double steps, final double angle, final double damage) {
        super.setHitbox(h);
        super.setSteps(steps);
        this.angle = angle;
        super.setContactDamage(damage);
    }

    @Override
    public void move() {
        Hitbox x = ms.movement(super.getHitbox(), super.getSteps(), this.angle);
        super.getHitbox().changePosition(x.getX(), x.getY());
    }
}
