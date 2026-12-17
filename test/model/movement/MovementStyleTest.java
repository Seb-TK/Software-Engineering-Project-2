package model.movement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import model.Direction;
import model.GameObject;
import model.Type_D_GameObject;
import org.junit.jupiter.api.Test;

class MovementStyleTest {

    private static final int W = 800;
    private static final int H = 800;

    private final MovementStyle style = new MovementStyle() {
        @Override
        public void move(GameObject o, int worldWidth, int worldHeight) {
        }
    };

    @Test
    void noneDoesNotMove() {
        GameObject d = new Type_D_GameObject(300, 300);
        assertFalse(style.step(d, Direction.NONE, W, H));
        assertEquals(300, d.getX());
        assertEquals(300, d.getY());
    }

    @Test
    void eachDirectionMovesOneStep() {
        GameObject d = new Type_D_GameObject(300, 300);
        style.step(d, Direction.UP, W, H);
        assertEquals(300 - d.getSpeed(), d.getY());
        style.step(d, Direction.DOWN, W, H);
        assertEquals(300, d.getY());
        style.step(d, Direction.LEFT, W, H);
        assertEquals(300 - d.getSpeed(), d.getX());
        style.step(d, Direction.RIGHT, W, H);
        assertEquals(300, d.getX());
    }

    @Test
    void moveInTheMiddleDoesNotHitAnEdge() {
        GameObject d = new Type_D_GameObject(300, 300);
        assertFalse(style.step(d, Direction.RIGHT, W, H));
        assertEquals(300 + d.getSpeed(), d.getX());
    }

    @Test
    void cannotMovePastTheTopEdge() {
        GameObject d = new Type_D_GameObject(300, 1);
        assertTrue(style.step(d, Direction.UP, W, H));
        assertEquals(0, d.getY());
    }

    @Test
    void cannotMovePastTheLeftEdge() {
        GameObject d = new Type_D_GameObject(2, 300);
        assertTrue(style.step(d, Direction.LEFT, W, H));
        assertEquals(0, d.getX());
    }

    @Test
    void cannotMovePastTheRightEdge() {
        GameObject d = new Type_D_GameObject(W, 300);
        style.step(d, Direction.RIGHT, W, H);
        assertEquals(W - d.getWidth(), d.getX());
    }

    @Test
    void cannotMovePastTheBottomEdge() {
        GameObject d = new Type_D_GameObject(300, H);
        assertTrue(style.step(d, Direction.DOWN, W, H));
        assertEquals(H - d.getHeight(), d.getY());
    }

    @Test
    void landingExactlyOnAnEdgeIsNotAHit() {
        GameObject d = new Type_D_GameObject(300, 0);
        d.setPosition(300, d.getSpeed());
        assertFalse(style.step(d, Direction.UP, W, H));
        assertEquals(0, d.getY());
    }
}
