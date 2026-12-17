package model.movement;

import java.util.List;
import model.Direction;
import model.GameObject;

public class UserControlledMovement extends MovementStyle {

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
            step(o, d, worldWidth, worldHeight);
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
