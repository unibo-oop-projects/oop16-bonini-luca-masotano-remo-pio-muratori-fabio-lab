package model;

import java.util.Collection;

public class GameModel {

    private Map m;
    private Player<HitboxCircle> p;
    private Collection<Player.Direction> pmove;

    public GameModel() {
        m = new Map();
        p = new Player<HitboxCircle>(new HitboxCircle(0, 0, 30), 5);
    }

    public void update(Collection<Player.Direction> pmove, boolean playerShoot) {
        p.update(pmove);
    }

    public Player<HitboxCircle> getPlayer() {
        return p;
    }
    
    public Map getMap() {
        return m;
    }

    public static boolean checkCollision() {
        return false;
    }

    private boolean checkCollision(final Hitbox a, final Hitbox b) {
        return false;
    }

}
