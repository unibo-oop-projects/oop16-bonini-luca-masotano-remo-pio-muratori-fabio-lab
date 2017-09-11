package model.strategies;

import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

public class Stactionary implements MovementStrategy {

    /**
     * 
     */
    private static final long serialVersionUID = -6192760818860887347L;

    @Override
    public Hitbox movement(HitboxCircle h, double steps, double delta) {
        return h;
    }

}
