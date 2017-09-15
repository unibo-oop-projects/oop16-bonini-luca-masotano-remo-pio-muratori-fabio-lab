package model.strategies;

import model.Direction;
import model.ModelVariables;
import model.hitbox.Hitbox;
import model.hitbox.HitboxCircle;

public class InputMovement implements MovementStrategy {

    @Override
    public Hitbox movement(HitboxCircle h, double steps, double delta) {
        double x = 0;
        double y = 0;

        if (ModelVariables.getMoveDirection().contains(Direction.RIGHT)) {
            x += 1;
        }
        if (ModelVariables.getMoveDirection().contains(Direction.LEFT)) {
            x -= 1;
        }
        if (ModelVariables.getMoveDirection().contains(Direction.UP)) {
            y -= 1;
        }
        if (ModelVariables.getMoveDirection().contains(Direction.DOWN)) {
            y += 1;
        }

        if (x != 0 || y != 0) {
            final double angle = Math.toDegrees(Math.atan2(x, -y));

            final double stepsx = steps * delta * Math.sin(angle * Math.PI / 180);
            final double stepsy = -steps * delta * Math.cos(angle * Math.PI / 180);

            return new Hitbox(h.getX() + stepsx, h.getY() + stepsy);
        }
        return h;
    }

}
