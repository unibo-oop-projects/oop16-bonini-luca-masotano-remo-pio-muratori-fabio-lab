package model.strategies;

import model.hitbox.Hitbox;

public class BulletMovement implements MovementStrategy {

    /**
     * 
     */
    private static final long serialVersionUID = -8343307789873174063L;
    private final double angle;

    public BulletMovement(final double angle) {
        this.angle = angle;
    }

    @Override
    public Hitbox movement(Hitbox h, double steps) {
        final double stepsx = steps * Math.sin(angle * Math.PI / 180);
        final double stepsy = -steps * Math.cos(angle * Math.PI / 180);
        return new Hitbox(h.getX() + stepsx, h.getY() + stepsy);
    }

}
