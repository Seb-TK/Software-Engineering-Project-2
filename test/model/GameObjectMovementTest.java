package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GameObjectMovementTest {

    private static final int W = 800;
    private static final int H = 800;

    @Test
    void noneDoesNotMove() {
        GameObject d = new Type_D_GameObject(300, 300);
        assertFalse(GameObjectMovement.move(d, Direction.NONE, W, H));
        assertEquals(300, d.getX());
        assertEquals(300, d.getY());
    }

    @Test
    void eachHelperMovesOneStep() {
        GameObject d = new Type_D_GameObject(300, 300);
        GameObjectMovement.moveUp(d, W, H);
        assertEquals(300 - d.getSpeed(), d.getY());
        GameObjectMovement.moveDown(d, W, H);
        assertEquals(300, d.getY());
        GameObjectMovement.moveLeft(d, W, H);
        assertEquals(300 - d.getSpeed(), d.getX());
        GameObjectMovement.moveRight(d, W, H);
        assertEquals(300, d.getX());
    }

    @Test
    void cannotMovePastTheLeftEdge() {
        GameObject d = new Type_D_GameObject(2, 300);
        assertTrue(GameObjectMovement.moveLeft(d, W, H));
        assertEquals(0, d.getX());
    }

    @Test
    void cannotMovePastTheBottomEdge() {
        GameObject d = new Type_D_GameObject(300, H);
        assertTrue(GameObjectMovement.moveDown(d, W, H));
        assertEquals(H - d.getHeight(), d.getY());
    }

    @Test
    void landingExactlyOnAnEdgeIsNotAHit() {
        GameObject d = new Type_D_GameObject(300, 0);
        d.setPosition(300, d.getSpeed());
        assertFalse(GameObjectMovement.moveUp(d, W, H));
        assertEquals(0, d.getY());
    }
}
