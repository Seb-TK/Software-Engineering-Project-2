package model.movement;

import model.Direction;
import model.GameObject;

public abstract class MovementStyle {

    public abstract void move(GameObject o, int worldWidth, int worldHeight);

    protected boolean step(GameObject o, Direction d, int worldWidth, int worldHeight) {
        if (d == Direction.NONE) {
            return false;
        }
        int newX = o.getX() + d.getXStep() * o.getSpeed();
        int newY = o.getY() + d.getYStep() * o.getSpeed();

        int clampedX = clamp(newX, worldWidth - o.getWidth());
        int clampedY = clamp(newY, worldHeight - o.getHeight());

        o.setPosition(clampedX, clampedY);

        return clampedX != newX || clampedY != newY;
    }

    private int clamp(int value, int max) {
        return Math.max(0, Math.min(value, max));
    }
}
