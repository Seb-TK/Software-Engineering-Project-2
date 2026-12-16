package model.movement;

import model.GameObject;
import model.GameObjectMovement;

/**
 * Keeps moving in the object's current direction and turns around at an edge.
 *
 * Used by BOTH Type A (starts UP/DOWN, so it bounces vertically) and Type C
 * (starts LEFT/RIGHT, so it bounces horizontally). One class, two behaviors:
 * the object's starting direction decides the axis. This replaces the
 * duplicated bounce code that used to live in A's and C's update().
 */
public class BounceMovement implements MovementBehavior {

    @Override
    public void move(GameObject o, int worldWidth, int worldHeight) {
        boolean hitEdge = GameObjectMovement.move(o, o.getDirection(), worldWidth, worldHeight);
        if (hitEdge) {
            o.setDirection(o.getDirection().opposite());
        }
    }
}
