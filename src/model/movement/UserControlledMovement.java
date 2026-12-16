package model.movement;

import java.util.List;
import model.Direction;
import model.GameObject;
import model.GameObjectMovement;

public class UserControlledMovement implements MovementBehavior {

    private List<Direction> heldDirections = List.of();

    public void setHeldDirections(List<Direction> heldOldestFirst) {
        heldDirections = List.copyOf(heldOldestFirst);
    }

    public void clear() {
        heldDirections = List.of();
    }

    @Override
    public void move(GameObject o, int worldWidth, int worldHeight) {
        Direction d = chooseDirection(o);
        if (d != Direction.NONE) {
            o.setDirection(d);
            GameObjectMovement.move(o, d, worldWidth, worldHeight);
        }
    }

    private Direction chooseDirection(GameObject o) {
        for (int i = heldDirections.size() - 1; i >= 0; i--) {
            Direction d = heldDirections.get(i);
            if (o.canMove(d)) {
                return d;
            }
        }
        return Direction.NONE;
    }
}
