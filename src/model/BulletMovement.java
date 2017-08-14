package model;

import javafx.geometry.Point2D;

public class BulletMovement implements MovementStrategy {

    @Override
    public Hitbox movement(Hitbox h, double steps, double angle) {
        double stepsx = steps*Math.sin(angle);
        double stepsy = steps*Math.cos(angle);
        return new Hitbox(h.getX() + stepsx, h.getY() + stepsy);
    }

}
