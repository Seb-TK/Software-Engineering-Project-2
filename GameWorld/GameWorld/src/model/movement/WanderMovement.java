package model.movement;

import model.Direction;
import model.GameObject;
import model.GameObjectMovement;

/**
 * Type B's behavior: keeps going in its current direction and turns clockwise
 * (UP -> RIGHT -> DOWN -> LEFT) when it hits an edge or every TURN_EVERY ticks,
 * so it wanders around instead of only tracing the border.
 *
 * This strategy has its own state (the tick counter), so every Type B needs
 * its own WanderMovement object. When B is deselected it gets the SAME object
 * back, so it picks up exactly where it left off.
 */
public class WanderMovement implements MovementBehavior {

    private static final int TURN_EVERY = 50; // ticks, about 1.25 s at 25 ms per tick

    private int ticksSinceTurn = 0;

    @Override
    public void move(GameObject o, int worldWidth, int worldHeight) {
        boolean hitEdge = GameObjectMovement.move(o, o.getDirection(), worldWidth, worldHeight);
        ticksSinceTurn++;
        if (hitEdge || ticksSinceTurn >= TURN_EVERY) {
            o.setDirection(turnClockwise(o.getDirection()));
            ticksSinceTurn = 0;
        }
    }

    private Direction turnClockwise(Direction d) {
        switch (d) {
            case UP:    return Direction.RIGHT;
            case RIGHT: return Direction.DOWN;
            case DOWN:  return Direction.LEFT;
            default:    return Direction.UP; // LEFT or NONE
        }
    }
}
