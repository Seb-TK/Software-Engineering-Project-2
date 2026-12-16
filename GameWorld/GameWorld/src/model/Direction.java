package model;

/**
 * The directions a GameObject can face or move in.
 *
 * An enum replaces the starter code's int constants (UP = 1, LEFT = 2, ...).
 * The compiler now rejects nonsense like setDirection(7), and it still counts
 * as a "shared system constant", which the spec allows to be static.
 */
public enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0),
    NONE(0, 0);

    // How one step in this direction changes x and y.
    // Screen coordinates: y grows DOWNWARD, so UP is -1.
    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    /** The direction pointing the other way (used when bouncing off an edge). */
    public Direction opposite() {
        switch (this) {
            case UP:    return DOWN;
            case DOWN:  return UP;
            case LEFT:  return RIGHT;
            case RIGHT: return LEFT;
            default:    return NONE;
        }
    }
}
