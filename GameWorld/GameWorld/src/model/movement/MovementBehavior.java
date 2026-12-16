package model.movement;

import model.GameObject;

/**
 * How a GameObject moves each tick: the STRATEGY interface.
 *
 * Every object holds one MovementBehavior and simply calls move() every tick.
 * Which behavior it holds can be swapped at runtime: pressing TAB gives the
 * selected object a UserControlledMovement and gives the previously selected
 * object its own default movement back. That swap is the Strategy pattern.
 */
public interface MovementBehavior {

    /** Moves the object one tick's worth, keeping it inside the world. */
    void move(GameObject o, int worldWidth, int worldHeight);
}
