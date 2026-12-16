package model;

import java.util.EnumSet;
import model.movement.StationaryMovement;

public class Type_D_GameObject extends GameObject {

    public Type_D_GameObject(int x, int y) {
        super(x, y, 8, Direction.UP,
                EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT),
                new StationaryMovement());
        addSprite(Direction.UP, "Type_D_Up.png");
        addSprite(Direction.DOWN, "Type_D_Down.png");
        addSprite(Direction.LEFT, "Type_D_Right.png");
        addSprite(Direction.RIGHT, "Type_D_Left.png");
    }
}
