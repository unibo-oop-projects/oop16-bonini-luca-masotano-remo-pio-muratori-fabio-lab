package model;

import model.hitbox.HitboxCircle;
import model.hitbox.HitboxRectangle;
import model.map.StandardRoom;

public final class Collisions {

    private Collisions() {

    }

    public static boolean checkBoundaryCollision(final HitboxCircle c) {
        // final HitboxCircle c = a.getHitbox();
        final HitboxRectangle room = StandardRoom.getRoomSpace();
        boolean result = false;

        // North
        if (c.getY() + c.getRadius() > room.getX() + room.getHeight()) {
            result = true;
            c.changePosition(c.getX(), room.getX() + room.getHeight() - c.getRadius());
        }

        if (c.getY() - c.getRadius() < room.getY()) {
            result = true;
            c.changePosition(c.getX(), room.getY() + c.getRadius());
        }

        if (c.getX() + c.getRadius() > room.getX() + room.getWidth()) {
            result = true;
            c.changePosition(room.getX() + room.getWidth() - c.getRadius(), c.getY());
        }

        if (c.getX() - c.getRadius() < room.getX()) {
            result = true;
            c.changePosition(room.getX() + c.getRadius(), c.getY());
        }

        return result;
    }
}
