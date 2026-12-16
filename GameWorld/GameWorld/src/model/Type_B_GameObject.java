package model;

import java.util.EnumSet;
import model.movement.WanderMovement;

/**
 * Moves up, down, left and right on its own, wandering around the screen
 * (see WanderMovement for the exact rules).
 */
public class Type_B_GameObject extends GameObject {

    public Type_B_GameObject(int x, int y) {
        super(x, y, 6, Direction.RIGHT,
                EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT),
                new WanderMovement());
        // Note: the provided file really is named with two underscores.
        addSprite(Direction.UP, "Type_B__Up.png");
        addSprite(Direction.DOWN, "Type_B_Down.png");
        // The provided Left/Right art is labeled backwards: "_Left.png" points
        // RIGHT and "_Right.png" points LEFT. Swap them here so the picture
        // matches the direction of travel. (Same for Types C and D.)
        addSprite(Direction.LEFT, "Type_B_Right.png");
        addSprite(Direction.RIGHT, "Type_B_Left.png");
    }
}
