package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.movement.UserControlledMovement;

/**
 * The game world (MODEL): which objects exist, which one is selected,
 * and how one tick of the game advances.
 *
 * Step 1: the object list and the selection are ordinary private fields of
 * ONE GameModel object, which MyMain creates and hands to the view and the
 * controller. No statics.
 *
 * Step 2: objects never ask "am I selected?". The model decides.
 *
 * Step 3 (Strategy pattern): the selected object is not special-cased in
 * update(). Selecting an object swaps a UserControlledMovement into it, and
 * deselecting gives it back its own default movement.
 */
public class GameModel {

    private final List<GameObject> objects = new ArrayList<>();
    private int selectedIndex = 0; // the first object is selected by default

    // ONE user-control strategy, handed to whichever object is selected.
    private final UserControlledMovement userMovement = new UserControlledMovement();

    private final int width;
    private final int height;

    public GameModel(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /** Adds an object. The first one added starts out selected. */
    public void addObject(GameObject o) {
        objects.add(o);
        if (objects.size() == 1) {
            o.setMovement(userMovement);
        }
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

    /**
     * TAB: select the next object, wrapping from the last back to the first.
     * This is where the strategies get swapped.
     */
    public void selectNext() {
        if (objects.isEmpty()) {
            return;
        }
        getSelected().restoreDefaultMovement();  // old one: back to its own behavior
        selectedIndex = (selectedIndex + 1) % objects.size();
        userMovement.clear();                    // new one starts from rest
        getSelected().setMovement(userMovement); // new one: user control
    }

    /**
     * Tells the model which arrow directions the user is holding, oldest
     * press first and newest press last. Only the selected object holds the
     * user-control strategy, so only it reacts.
     */
    public void steerSelected(List<Direction> heldOldestFirst) {
        userMovement.setHeldDirections(heldOldestFirst);
    }

    /** Convenience version for a single direction (NONE = stop). */
    public void steerSelected(Direction d) {
        steerSelected(d == Direction.NONE ? List.of() : List.of(d));
    }

    /**
     * Advances the game by one tick: every object moves using whatever
     * strategy it currently holds. No special case for the selected one.
     */
    public void update() {
        for (GameObject o : objects) {
            o.update(width, height);
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
