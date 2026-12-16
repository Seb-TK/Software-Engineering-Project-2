package model;

/**
 * Shared movement helpers (MODEL).
 *
 * Every method is static because this is a pure utility class: it holds no
 * data of its own. The spec allows statics for "utility operations", which is
 * the difference between this and the static list we removed in step 1.
 *
 * All methods keep the object inside the world and return true when it hit an
 * edge, so callers can decide what to do (bounce, turn, stop...).
 */
public final class GameObjectMovement {

    // Private constructor: nobody should ever create a GameObjectMovement.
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

    /**
     * Moves the object one step (its speed, in pixels) in direction d,
     * then clamps it so it stays fully on screen.
     *
     * @return true if the object ended up touching an edge it was moving into
     */
    public static boolean move(GameObject o, Direction d, int worldWidth, int worldHeight) {
        if (d == Direction.NONE) {
            return false;
        }
        return moveBy(o, d.getDx() * o.getSpeed(), d.getDy() * o.getSpeed(),
                worldWidth, worldHeight);
    }

    /**
     * Moves the object by (dx, dy) pixels, then clamps it so it stays
     * fully on screen.
     *
     * @return true if clamping was needed (the object hit an edge)
     */
    private static boolean moveBy(GameObject o, int dx, int dy, int worldWidth, int worldHeight) {
        int newX = o.getX() + dx;
        int newY = o.getY() + dy;

        int maxX = worldWidth - o.getWidth();
        int maxY = worldHeight - o.getHeight();

        // Clamp: Math.max/min keep a value inside [0, max].
        int clampedX = Math.max(0, Math.min(newX, maxX));
        int clampedY = Math.max(0, Math.min(newY, maxY));

        o.setPosition(clampedX, clampedY);

        // We hit an edge if clamping had to change the position.
        return clampedX != newX || clampedY != newY;
    }
}
