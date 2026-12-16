package model;

public final class GameObjectMovement {

    private GameObjectMovement() {
    }

    public static boolean moveUp(GameObject o, int worldWidth, int worldHeight) {
        return move(o, Direction.UP, worldWidth, worldHeight);
    }

    public static boolean moveDown(GameObject o, int worldWidth, int worldHeight) {
        return move(o, Direction.DOWN, worldWidth, worldHeight);
    }

    public static boolean moveLeft(GameObject o, int worldWidth, int worldHeight) {
        return move(o, Direction.LEFT, worldWidth, worldHeight);
    }

    public static boolean moveRight(GameObject o, int worldWidth, int worldHeight) {
        return move(o, Direction.RIGHT, worldWidth, worldHeight);
    }

    public static boolean move(GameObject o, Direction d, int worldWidth, int worldHeight) {
        if (d == Direction.NONE) {
            return false;
        }
        return moveBy(o, d.getDx() * o.getSpeed(), d.getDy() * o.getSpeed(),
                worldWidth, worldHeight);
    }

    private static boolean moveBy(GameObject o, int dx, int dy, int worldWidth, int worldHeight) {
        int newX = o.getX() + dx;
        int newY = o.getY() + dy;

        int maxX = worldWidth - o.getWidth();
        int maxY = worldHeight - o.getHeight();

        int clampedX = Math.max(0, Math.min(newX, maxX));
        int clampedY = Math.max(0, Math.min(newY, maxY));

        o.setPosition(clampedX, clampedY);

        return clampedX != newX || clampedY != newY;
    }
}
