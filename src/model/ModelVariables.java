package model;

import java.util.Collection;
import java.util.List;

import model.hitbox.Hitbox;

public final class ModelVariables {

    private static Hitbox p;
    private static Collection<Direction> moveInput;
    private static Collection<Direction> shootInput;

    private ModelVariables() {

    }

    public static void updateAll(Hitbox player, List<Direction> move, List<Direction> shoot) {
        updateInputs(move, shoot);
        updatePlayerPosition(player);
    }

    public static void updateInputs(Collection<Direction> pmove, Collection<Direction> playerShoot) {
        moveInput = pmove;
        shootInput = playerShoot;
    }

    public static void updatePlayerPosition(Hitbox player) {
        p = player;
    }

    public static Collection<Direction> getMoveDirection() {
        return moveInput;
    }

    public static Collection<Direction> getShootDirection() {
        return shootInput;
    }

    public static Hitbox getPlayerPosition() {
        return p;
    }
}
