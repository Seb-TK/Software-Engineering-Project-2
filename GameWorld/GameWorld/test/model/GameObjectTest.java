package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Tests for movement, edge clamping, and each type's own behavior. */
class GameObjectTest {

    private static final int W = 800;
    private static final int H = 800;

    @Test
    void moveInTheMiddleDoesNotHitAnEdge() {
        GameObject d = new Type_D_GameObject(300, 300);
        assertFalse(GameObjectMovement.moveRight(d, W, H));
        assertEquals(300 + d.getSpeed(), d.getX());
    }

    @Test
    void cannotMovePastTheTopEdge() {
        GameObject d = new Type_D_GameObject(300, 1);
        assertTrue(GameObjectMovement.moveUp(d, W, H));
        assertEquals(0, d.getY());
    }

    @Test
    void cannotMovePastTheRightEdge() {
        GameObject d = new Type_D_GameObject(W, 300);
        GameObjectMovement.moveRight(d, W, H);
        assertEquals(W - d.getWidth(), d.getX());
    }

    @Test
    void typeAOnlyMovesVertically() {
        GameObject a = new Type_A_GameObject(300, 300);
        for (int i = 0; i < 500; i++) {
            a.update(W, H);
            assertEquals(300, a.getX());
        }
    }

    @Test
    void typeABouncesOffTheBottom() {
        GameObject a = new Type_A_GameObject(300, H); // starts moving down, at the bottom
        a.update(W, H);
        assertEquals(Direction.UP, a.getDirection());
    }

    @Test
    void typeCOnlyMovesHorizontally() {
        GameObject c = new Type_C_GameObject(300, 300);
        for (int i = 0; i < 500; i++) {
            c.update(W, H);
            assertEquals(300, c.getY());
        }
    }

    @Test
    void typeBStaysOnScreen() {
        GameObject b = new Type_B_GameObject(300, 300);
        for (int i = 0; i < 2000; i++) {
            b.update(W, H);
            assertTrue(b.getX() >= 0 && b.getY() >= 0);
            assertTrue(b.getX() <= W && b.getY() <= H);
        }
    }

    @Test
    void typeDDoesNotMoveOnItsOwn() {
        GameObject d = new Type_D_GameObject(300, 300);
        d.update(W, H);
        assertEquals(300, d.getX());
        assertEquals(300, d.getY());
    }

    @Test
    void eachTypeOnlyAllowsItsOwnDirections() {
        GameObject a = new Type_A_GameObject(0, 0);
        GameObject b = new Type_B_GameObject(0, 0);
        GameObject c = new Type_C_GameObject(0, 0);
        GameObject d = new Type_D_GameObject(0, 0);
        assertTrue(a.canMove(Direction.UP) && a.canMove(Direction.DOWN));
        assertFalse(a.canMove(Direction.LEFT) || a.canMove(Direction.RIGHT));
        assertTrue(c.canMove(Direction.LEFT) && c.canMove(Direction.RIGHT));
        assertFalse(c.canMove(Direction.UP) || c.canMove(Direction.DOWN));
        for (Direction dir : new Direction[] { Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT }) {
            assertTrue(b.canMove(dir));
            assertTrue(d.canMove(dir));
        }
    }

    @Test
    void disallowedDirectionIsIgnored() {
        GameObject a = new Type_A_GameObject(300, 300);
        Direction before = a.getDirection();
        a.setDirection(Direction.LEFT);
        assertEquals(before, a.getDirection());
    }

    @Test
    void directionChangeSwapsTheImage() {
        GameObject d = new Type_D_GameObject(300, 300);
        d.setDirection(Direction.LEFT);
        javax.swing.Icon left = d.getImage();
        d.setDirection(Direction.RIGHT);
        assertFalse(left == d.getImage());
    }
}
