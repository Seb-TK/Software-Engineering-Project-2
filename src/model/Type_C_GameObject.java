package model;

import java.util.EnumSet;
import model.movement.BounceMovement;

public class Type_C_GameObject extends GameObject {

    public Type_C_GameObject(int x, int y) {
        super(x, y, 6, Direction.LEFT,
                EnumSet.of(Direction.LEFT, Direction.RIGHT),
                new BounceMovement());
        addSprite(Direction.LEFT, "Type_C_Right.png");
        addSprite(Direction.RIGHT, "Type_C_Left.png");
    }
}
