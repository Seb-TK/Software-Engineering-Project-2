package model;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import javax.swing.Icon;
import javax.swing.ImageIcon;

/**
 * Parent class for every object in the game world (MODEL).
 *
 * Holds what ALL game objects share: a position, a speed, a facing direction,
 * and one image per direction. Each subclass (Type_A ... Type_D) decides only
 * how it behaves on its own, by implementing update().
 *
 * Note for later: this class holds Icons, which are a Swing type, so the model
 * depends on Swing a little. That matches the current UML. Moving images into
 * the view is an optional cleanup for step 5.
 */
public abstract class GameObject {

    private int x;
    private int y;
    private final int speed;
    private Direction direction;

    // The directions this type may EVER move in, whether moving on its own or
    // under user control (Task 3). EnumSet is a Set specialized for enums.
    private final Set<Direction> allowedDirections;

    // One image per direction this object has art for.
    // EnumMap is a Map that is specialized (and fast) for enum keys.
    private final Map<Direction, Icon> sprites = new EnumMap<>(Direction.class);
    // The image currently shown.
    private Icon currentImage;

    protected GameObject(int x, int y, int speed, Direction startDirection,
                         Set<Direction> allowedDirections) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        // Copy, so nobody outside can change our rules after construction.
        this.allowedDirections = EnumSet.copyOf(allowedDirections);
        this.direction = startDirection;
    }

    /** Step 4: may this object move in direction d? */
    public boolean canMove(Direction d) {
        return allowedDirections.contains(d);
    }

    /**
     * What this object does on its own each tick when it is NOT selected.
     * Every subclass must fill this in. This is the polymorphic method the
     * model calls on every object without knowing its type.
     *
     * TODO (step 3): A, B and C all repeat similar "move, then bounce" logic
     * here. Turning movement into a swappable MovementBehavior (Strategy
     * pattern) removes that duplication.
     */
    public abstract void update(int worldWidth, int worldHeight);

    // ---------------------------------------------------------------
    // Images
    // ---------------------------------------------------------------

    /** Subclasses call this in their constructor to register their art. */
    protected void addSprite(Direction d, String fileName) {
        ImageIcon icon = new ImageIcon("images/" + fileName);
        // ImageIcon does NOT throw when a file is missing. It just reports a
        // width of -1, which would silently break the edge math. Fail loudly.
        if (icon.getIconWidth() <= 0) {
            throw new IllegalStateException("Could not load images/" + fileName
                    + " (is the working directory the project folder?)");
        }
        sprites.put(d, icon);
        if (currentImage == null || d == direction) {
            currentImage = icon;
        }
    }

    public Icon getImage() {
        return currentImage;
    }

    public int getWidth() {
        return currentImage.getIconWidth();
    }

    public int getHeight() {
        return currentImage.getIconHeight();
    }

    // ---------------------------------------------------------------
    // Getters and setters (the only way other classes touch the fields)
    // ---------------------------------------------------------------

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getSpeed() {
        return speed;
    }

    public Direction getDirection() {
        return direction;
    }

    /**
     * Changes which way the object faces, and swaps to the matching image.
     *
     * Step 4: a direction this object isn't allowed to move in is ignored.
     * The object enforces its own rule here, so no other class can break it
     * (encapsulation), e.g. a Type A can never be turned LEFT.
     */
    public void setDirection(Direction d) {
        if (!canMove(d)) {
            return;
        }
        this.direction = d;
        Icon icon = sprites.get(d);
        if (icon != null) {
            currentImage = icon;
        }
    }
}
