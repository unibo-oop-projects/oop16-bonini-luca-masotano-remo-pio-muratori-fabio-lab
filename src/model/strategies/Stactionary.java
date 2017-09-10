package model.strategies;

import model.hitbox.Hitbox;

public class Stactionary implements MovementStrategy {

    /**
     * 
     */
    private static final long serialVersionUID = -6192760818860887347L;

    @Override
    public Hitbox movement(Hitbox h, double steps, double angle) {
        return h;
    }

}
