package model;

import java.util.EnumSet;
import model.movement.WanderMovement;

public class Type_B_GameObject extends GameObject {

    public Type_B_GameObject(int x, int y) {
        super(x, y, 6, Direction.RIGHT,
                EnumSet.of(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT),
                new WanderMovement());
        addSprite(Direction.UP, "Type_B__Up.png");
        addSprite(Direction.DOWN, "Type_B_Down.png");
        addSprite(Direction.LEFT, "Type_B_Right.png");
        addSprite(Direction.RIGHT, "Type_B_Left.png");
    }
}
