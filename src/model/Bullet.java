package model;

public class Bullet extends MovableEntity {

    public Bullet(final int x, final int y, final int width, final int height, final int steps) {
        super.setHitbox(HitboxStaticFactory.getRectangularHitbox(x, y, width, height));
        super.setSteps(steps);
    }

    @Override
    public void move() {
        // TODO Auto-generated method stub

    }

}
