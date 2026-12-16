package model.movement;

import model.Direction;
import model.GameObject;
import model.GameObjectMovement;

public class WanderMovement implements MovementBehavior {

    private static final int TURN_EVERY = 50;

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
            default:    return Direction.UP;
        }
    }
}
