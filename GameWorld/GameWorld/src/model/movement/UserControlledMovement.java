package model.movement;

import java.util.List;
import model.Direction;
import model.GameObject;
import model.GameObjectMovement;

/**
 * Moves the object from the user's arrow keys. TAB gives this strategy to
 * whichever object is selected.
 *
 * The controller sends the held arrow keys in the order they were pressed
 * (oldest first, newest last). "Last key pressed wins", but only among
 * directions the object is allowed to move in (Task 3). For example, Type A
 * holding UP and then pressing RIGHT keeps moving UP, because RIGHT isn't
 * one of A's directions.
 */
public class UserControlledMovement implements MovementBehavior {

    private List<Direction> heldDirections = List.of();

    /** Copies the list, so the caller can't change it behind our back. */
    public void setHeldDirections(List<Direction> heldOldestFirst) {
        heldDirections = List.copyOf(heldOldestFirst);
    }

    /** Forget all held keys (used when TAB hands control to a new object). */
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

    /** Walks the held keys from NEWEST to oldest; first allowed one wins. */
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
