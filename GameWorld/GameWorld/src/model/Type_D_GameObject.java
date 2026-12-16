package model;

import java.util.EnumSet;

/**
 * Only moves under user control (arrow keys), so on its own it does nothing.
 * When it is selected, the model moves it from the user's input instead.
 */
public class Type_D_GameObject extends GameObject {

    public Type_D_GameObject(int x, int y) {
        super(x, y, 8, Direction.UP,
                EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT));
        addSprite(Direction.UP, "Type_D_Up.png");
        addSprite(Direction.DOWN, "Type_D_Down.png");
        // Provided art is labeled backwards (see Type_B_GameObject).
        addSprite(Direction.LEFT, "Type_D_Right.png");
        addSprite(Direction.RIGHT, "Type_D_Left.png");
    }

    @Override
    public void update(int worldWidth, int worldHeight) {
        // Intentionally empty: D has no autonomous behavior.
    }
}
