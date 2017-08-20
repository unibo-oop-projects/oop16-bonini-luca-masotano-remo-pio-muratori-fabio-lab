package model;

public class Stactionary implements MovementStrategy {

    @Override
    public Hitbox movement(Hitbox h, double steps, double angle) {
        return h;
    }

}
