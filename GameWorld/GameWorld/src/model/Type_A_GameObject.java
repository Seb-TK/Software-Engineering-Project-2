package model;

import java.util.EnumSet;

/** Moves up and down on its own, bouncing off the top and bottom edges. */
public class Type_A_GameObject extends GameObject {

    public Type_A_GameObject(int x, int y) {
        super(x, y, 6, Direction.DOWN, EnumSet.of(Direction.UP, Direction.DOWN));
        addSprite(Direction.UP, "Type_A_Up.png");
        addSprite(Direction.DOWN, "Type_A_Down.png");
    }

    @Override
    public void update(int worldWidth, int worldHeight) {
        boolean hitEdge = GameObjectMovement.move(this, getDirection(), worldWidth, worldHeight);
        if (hitEdge) {
            setDirection(getDirection().opposite());
        }
    }
}
