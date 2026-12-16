package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.movement.UserControlledMovement;

public class GameModel {

    private final List<GameObject> objects = new ArrayList<>();
    private int selectedIndex = 0;

    private final UserControlledMovement userMovement = new UserControlledMovement();

    private final int width;
    private final int height;

    public GameModel(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addObject(GameObject o) {
        objects.add(o);
        if (objects.size() == 1) {
            o.setMovement(userMovement);
        }
    }

    public List<GameObject> getObjects() {
        return Collections.unmodifiableList(objects);
    }

    public GameObject getSelected() {
        if (objects.isEmpty()) {
            return null;
        }
        return objects.get(selectedIndex);
    }

    public void selectNext() {
        if (objects.isEmpty()) {
            return;
        }
        getSelected().restoreDefaultMovement();
        selectedIndex = (selectedIndex + 1) % objects.size();
        userMovement.clear();
        getSelected().setMovement(userMovement);
    }

    public void steerSelected(List<Direction> heldOldestFirst) {
        userMovement.setHeldDirections(heldOldestFirst);
    }

    public void steerSelected(Direction d) {
        steerSelected(d == Direction.NONE ? List.of() : List.of(d));
    }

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
