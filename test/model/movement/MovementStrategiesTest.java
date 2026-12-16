package model.movement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import model.Direction;
import model.GameObject;
import model.Type_A_GameObject;
import model.Type_B_GameObject;
import model.Type_C_GameObject;
import model.Type_D_GameObject;
import org.junit.jupiter.api.Test;

class MovementStrategiesTest {

    private static final int W = 800;
    private static final int H = 800;

    @Test
    void bounceKeepsGoingUntilAnEdge() {
        GameObject a = new Type_A_GameObject(300, 300);
        MovementBehavior bounce = new BounceMovement();
        bounce.move(a, W, H);
        assertEquals(Direction.DOWN, a.getDirection());
        assertEquals(300 + a.getSpeed(), a.getY());
    }

    @Test
    void bounceReversesAtAnEdge() {
        GameObject c = new Type_C_GameObject(0, 300);
        new BounceMovement().move(c, W, H);
        assertEquals(Direction.RIGHT, c.getDirection());
    }

    @Test
    void wanderTurnsClockwiseAtAnEdge() {
        GameObject b = new Type_B_GameObject(W, 300);
        new WanderMovement().move(b, W, H);
        assertEquals(Direction.DOWN, b.getDirection());
    }

    @Test
    void wanderTurnsClockwiseAfterAWhileWithoutAnEdge() {
        GameObject b = new Type_B_GameObject(0, 300);
        MovementBehavior wander = new WanderMovement();
        for (int i = 0; i < 49; i++) {
            wander.move(b, 5000, 5000);
            assertEquals(Direction.RIGHT, b.getDirection());
        }
        wander.move(b, 5000, 5000);
        assertEquals(Direction.DOWN, b.getDirection());
    }

    @Test
    void wanderFollowsTheFullClockwiseCycle() {
        GameObject b = new Type_B_GameObject(400, 400);
        MovementBehavior wander = new WanderMovement();
        Direction[] expected = { Direction.DOWN, Direction.LEFT, Direction.UP, Direction.RIGHT };
        for (Direction next : expected) {
            for (int i = 0; i < 50; i++) {
                wander.move(b, 100000, 100000);
            }
            assertEquals(next, b.getDirection());
        }
    }

    @Test
    void stationaryNeverMoves() {
        GameObject d = new Type_D_GameObject(300, 300);
        MovementBehavior still = new StationaryMovement();
        for (int i = 0; i < 100; i++) {
            still.move(d, W, H);
        }
        assertEquals(300, d.getX());
        assertEquals(300, d.getY());
    }

    @Test
    void userControlledDoesNothingWithNoKeys() {
        GameObject d = new Type_D_GameObject(300, 300);
        new UserControlledMovement().move(d, W, H);
        assertEquals(300, d.getX());
        assertEquals(300, d.getY());
    }

    @Test
    void userControlledUsesTheNewestKey() {
        GameObject d = new Type_D_GameObject(300, 300);
        UserControlledMovement user = new UserControlledMovement();
        user.setHeldDirections(List.of(Direction.UP, Direction.LEFT));
        user.move(d, W, H);
        assertEquals(300 - d.getSpeed(), d.getX());
        assertEquals(300, d.getY());
        assertEquals(Direction.LEFT, d.getDirection());
    }

    @Test
    void userControlledSkipsDirectionsTheObjectCannotUse() {
        GameObject c = new Type_C_GameObject(300, 300);
        UserControlledMovement user = new UserControlledMovement();
        user.setHeldDirections(List.of(Direction.RIGHT, Direction.UP));
        user.move(c, W, H);
        assertEquals(300 + c.getSpeed(), c.getX());
        assertEquals(300, c.getY());
    }

    @Test
    void userControlledStopsWhenOnlyBlockedKeysAreHeld() {
        GameObject a = new Type_A_GameObject(300, 300);
        UserControlledMovement user = new UserControlledMovement();
        user.setHeldDirections(List.of(Direction.LEFT, Direction.RIGHT));
        user.move(a, W, H);
        assertEquals(300, a.getX());
        assertEquals(300, a.getY());
    }

    @Test
    void clearForgetsHeldKeys() {
        GameObject d = new Type_D_GameObject(300, 300);
        UserControlledMovement user = new UserControlledMovement();
        user.setHeldDirections(List.of(Direction.UP));
        user.clear();
        user.move(d, W, H);
        assertEquals(300, d.getY());
    }
}
