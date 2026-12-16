package model;

import java.util.EnumSet;

/** Moves left and right on its own, bouncing off the side edges. */
public class Type_C_GameObject extends GameObject {

    public Type_C_GameObject(int x, int y) {
        super(x, y, 6, Direction.LEFT, EnumSet.of(Direction.LEFT, Direction.RIGHT));
        // Provided art is labeled backwards (see Type_B_GameObject).
        addSprite(Direction.LEFT, "Type_C_Right.png");
        addSprite(Direction.RIGHT, "Type_C_Left.png");
    }

    @Override
    public void update(int worldWidth, int worldHeight) {
        boolean hitEdge = GameObjectMovement.move(this, getDirection(), worldWidth, worldHeight);
        if (hitEdge) {
            setDirection(getDirection().opposite());
        }
    }
}
