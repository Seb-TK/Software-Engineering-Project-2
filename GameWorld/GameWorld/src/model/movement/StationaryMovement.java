package model.movement;

import model.GameObject;

/** Type D's behavior when not selected: stay put. */
public class StationaryMovement implements MovementBehavior {

    @Override
    public void move(GameObject o, int worldWidth, int worldHeight) {
        // Intentionally empty: D only moves under user control.
    }
}
