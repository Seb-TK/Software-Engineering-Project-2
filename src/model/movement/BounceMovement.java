package model.movement;

import model.GameObject;

public class BounceMovement extends MovementStyle {

    @Override
    public void move(GameObject o, int worldWidth, int worldHeight) {
        boolean hitEdge = step(o, o.getDirection(), worldWidth, worldHeight);
        if (hitEdge) {
            o.setDirection(o.getDirection().opposite());
        }
    }
}
