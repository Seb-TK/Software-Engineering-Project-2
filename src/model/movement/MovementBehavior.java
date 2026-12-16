package model.movement;

import model.GameObject;

public interface MovementBehavior {

    void move(GameObject o, int worldWidth, int worldHeight);
}
