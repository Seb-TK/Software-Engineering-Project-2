package model.movement;

import model.GameObject;
import model.GameObjectMovement;

public class BounceMovement implements MovementBehavior {

    @Override
    public void move(GameObject o, int worldWidth, int worldHeight) {
        boolean hitEdge = GameObjectMovement.move(o, o.getDirection(), worldWidth, worldHeight);
        if (hitEdge) {
            o.setDirection(o.getDirection().opposite());
        }
    }
}
