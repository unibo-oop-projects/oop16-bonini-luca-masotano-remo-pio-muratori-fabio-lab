package model;

import java.util.Collection;

/**
 * 
 * Contains all the model entities and performs all the needed operation.
 *
 */
public class GameModel {

    private Map m;
    private Player<HitboxCircle> p;
    private Collection<Player.Direction> pmove;

    public GameModel() {
        m = new Map();
        p = new Player<HitboxCircle>(new HitboxCircle(30, 30, 10), 5);
    }

    public void update(Collection<Player.Direction> pmove, boolean playerShoot) {
        p.setInputs(pmove);
        p.move();
    }

    public Player<HitboxCircle> getPlayer() {
        return p;
    }

    public Map getMap() {
        return m;
    }

    private boolean checkCollision(final Hitbox a, final Hitbox b) {
        return false;
    }

}
