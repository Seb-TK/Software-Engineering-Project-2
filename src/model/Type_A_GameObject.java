package model;

import java.util.EnumSet;
import model.movement.BounceMovement;

public class Type_A_GameObject extends GameObject {

    public Type_A_GameObject(int x, int y) {
        super(x, y, 6, Direction.DOWN,
                EnumSet.of(Direction.UP, Direction.DOWN),
                new BounceMovement());
        addSprite(Direction.UP, "Type_A_Up.png");
        addSprite(Direction.DOWN, "Type_A_Down.png");
    }
}
