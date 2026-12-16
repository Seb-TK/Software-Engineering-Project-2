package model;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import model.movement.MovementBehavior;

public abstract class GameObject {

    private int x;
    private int y;
    private final int speed;
    private Direction direction;

    private final Set<Direction> allowedDirections;

    private final Map<Direction, Icon> sprites = new EnumMap<>(Direction.class);
    private Icon currentImage;

    private final MovementBehavior defaultMovement;
    private MovementBehavior movement;

    protected GameObject(int x, int y, int speed, Direction startDirection,
                         Set<Direction> allowedDirections,
                         MovementBehavior defaultMovement) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.allowedDirections = EnumSet.copyOf(allowedDirections);
        this.direction = startDirection;
        this.defaultMovement = defaultMovement;
        this.movement = defaultMovement;
    }

    public boolean canMove(Direction d) {
        return allowedDirections.contains(d);
    }

    public void update(int worldWidth, int worldHeight) {
        movement.move(this, worldWidth, worldHeight);
    }

    public void setMovement(MovementBehavior newMovement) {
        this.movement = newMovement;
    }

    public void restoreDefaultMovement() {
        this.movement = defaultMovement;
    }

    public MovementBehavior getMovement() {
        return movement;
    }

    protected void addSprite(Direction d, String fileName) {
        ImageIcon icon = new ImageIcon("images/" + fileName);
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
