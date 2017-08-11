package model;

public class GameModel {
    
    Map m;
    Player p;
    
    GameModel(){
        m = new Map();
    }

    public void update() {

    }

    public static boolean checkCollision() {
        return false;
    }

    private boolean checkCollision(final Hitbox a, final Hitbox b) {
        return false;
    }

}
