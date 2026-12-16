package model;

import java.util.EnumSet;

/**
 * Moves up, down, left and right on its own.
 *
 * Behavior: keeps going in its current direction, and turns clockwise
 * (UP -> RIGHT -> DOWN -> LEFT) whenever it hits an edge or every
 * TURN_EVERY ticks, so it wanders around instead of only tracing the border.
 */
public class Type_B_GameObject extends GameObject {

    private static final int TURN_EVERY = 50; // ticks, about 1.25 s at 25 ms per tick

    private int ticksSinceTurn = 0;

    public Type_B_GameObject(int x, int y) {
        super(x, y, 6, Direction.RIGHT,
                EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT));
        // Note: the provided file really is named with two underscores.
        addSprite(Direction.UP, "Type_B__Up.png");
        addSprite(Direction.DOWN, "Type_B_Down.png");
        // The provided Left/Right art is labeled backwards: "_Left.png" points
        // RIGHT and "_Right.png" points LEFT. Swap them here so the picture
        // matches the direction of travel. (Same for Types C and D.)
        addSprite(Direction.LEFT, "Type_B_Right.png");
        addSprite(Direction.RIGHT, "Type_B_Left.png");
    }

    @Override
    public void update(int worldWidth, int worldHeight) {
        boolean hitEdge = GameObjectMovement.move(this, getDirection(), worldWidth, worldHeight);
        ticksSinceTurn++;
        if (hitEdge || ticksSinceTurn >= TURN_EVERY) {
            setDirection(turnClockwise(getDirection()));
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
