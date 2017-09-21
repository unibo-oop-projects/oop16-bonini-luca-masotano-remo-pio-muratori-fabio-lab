package model.strategies;

import model.utils.ModelVariables;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

/**
 * 
 */
public class ChaseTheTarget implements MovementStrategy {

    /**
     * 
     */
    private static final long serialVersionUID = 476223046086565958L;

    @Override
    public Hitbox movement(final HitboxCircle h, final double steps, final double delta) {
        final double angle = Math.toDegrees(Math.atan2(ModelVariables.getPlayerPosition().getX() - h.getX(),
                -(ModelVariables.getPlayerPosition().getY() - h.getY())));

        final double stepsx = steps * delta * Math.sin(angle * Math.PI / 180);
        final double stepsy = -steps * delta * Math.cos(angle * Math.PI / 180);
        return new Hitbox(h.getX() + stepsx, h.getY() + stepsy);
    }

}
