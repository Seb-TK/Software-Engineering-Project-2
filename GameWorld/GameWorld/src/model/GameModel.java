package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The game world (MODEL): which objects exist, which one is selected,
 * and how one tick of the game advances.
 *
 * Step 1 lives here: the object list and the selection used to be statics.
 * Now they are ordinary private fields of ONE GameModel object, which MyMain
 * creates and hands to the view and the controller.
 *
 * Step 2 lives here too: objects never ask "am I selected?". The model knows
 * which one is selected and treats it differently in update().
 */
public class GameModel {

    private final List<GameObject> objects = new ArrayList<>();
    private int selectedIndex = 0; // the first object is selected by default

    // Directions the user is holding, in the order they were pressed
    // (oldest first, newest last). The newest one wins: "last key pressed".
    private List<Direction> heldDirections = List.of();

    private final int width;
    private final int height;

    public GameModel(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addObject(GameObject o) {
        objects.add(o);
    }

    /**
     * Read-only view of the objects. Callers (like the view) can loop over it,
     * but they cannot add or remove objects behind the model's back.
     */
    public List<GameObject> getObjects() {
        return Collections.unmodifiableList(objects);
    }

    /** The currently selected object, or null if the world is empty. */
    public GameObject getSelected() {
        if (objects.isEmpty()) {
            return null;
        }
        return objects.get(selectedIndex);
    }

    /** TAB: select the next object, wrapping from the last back to the first. */
    public void selectNext() {
        if (objects.isEmpty()) {
            return;
        }
        heldDirections = List.of(); // start the newly selected object from rest
        selectedIndex = (selectedIndex + 1) % objects.size();
    }

    /**
     * Tells the model which directions the user is holding, oldest press
     * first and newest press last. List.copyOf keeps our own copy, so the
     * caller can't change it behind our back.
     */
    public void steerSelected(List<Direction> heldOldestFirst) {
        heldDirections = List.copyOf(heldOldestFirst);
    }

    /** Convenience version for a single direction (NONE = stop). */
    public void steerSelected(Direction d) {
        steerSelected(d == Direction.NONE ? List.of() : List.of(d));
    }

    /**
     * Advances the game by one tick.
     * - The selected object moves from the user's input.
     * - Every other object runs its own behavior (polymorphism: update()).
     * Because unselected objects always fall back to update(), an object
     * "returns to its original behavior" as soon as TAB moves on.
     *
     * TODO (step 3): with a Strategy, this if/else becomes "every object just
     * calls its current movement", and TAB swaps the selected one's movement.
     */
    public void update() {
        for (int i = 0; i < objects.size(); i++) {
            GameObject o = objects.get(i);
            if (i == selectedIndex) {
                Direction d = chooseDirection(o);
                if (d != Direction.NONE) {
                    o.setDirection(d);
                    GameObjectMovement.move(o, d, width, height);
                }
            } else {
                o.update(width, height);
            }
        }
    }

    /**
     * "Last key pressed wins", restricted to what this object may do (step 4).
     * Walks the held keys from NEWEST to oldest and returns the first one the
     * object is allowed to move in.
     *
     * Example for Type A (up/down only): hold UP, then also press RIGHT.
     * RIGHT is newest but not allowed, so A keeps moving UP.
     * Release RIGHT while UP is still held -> still UP.
     * Release UP -> nothing allowed is held -> NONE (stand still).
     */
    private Direction chooseDirection(GameObject o) {
        for (int i = heldDirections.size() - 1; i >= 0; i--) {
            Direction d = heldDirections.get(i);
            if (o.canMove(d)) {
                return d;
            }
        }
        return Direction.NONE;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
