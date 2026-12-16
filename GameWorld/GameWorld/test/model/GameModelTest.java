package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests for selection (TAB) and how the selected object is moved.
 * None of these open a window: the model doesn't need the view or controller.
 */
class GameModelTest {

    private GameModel model;
    private GameObject a;
    private GameObject c;
    private GameObject d;

    @BeforeEach
    void setUp() {
        model = new GameModel(800, 800);
        a = new Type_A_GameObject(300, 300);
        c = new Type_C_GameObject(300, 500);
        d = new Type_D_GameObject(100, 100);
        model.addObject(a);
        model.addObject(c);
        model.addObject(d);
    }

    @Test
    void firstObjectIsSelectedByDefault() {
        assertSame(a, model.getSelected());
    }

    @Test
    void emptyModelHasNoSelection() {
        GameModel empty = new GameModel(800, 800);
        assertNull(empty.getSelected());
        empty.selectNext(); // must not crash
        assertNull(empty.getSelected());
    }

    @Test
    void selectNextMovesToTheNextObject() {
        model.selectNext();
        assertSame(c, model.getSelected());
    }

    @Test
    void selectNextWrapsAroundToTheFirst() {
        model.selectNext();
        model.selectNext();
        model.selectNext();
        assertSame(a, model.getSelected());
    }

    @Test
    void selectedObjectDoesNotMoveOnItsOwn() {
        // A normally moves down every tick; while selected with no key held it stays put.
        int startY = a.getY();
        model.update();
        assertEquals(startY, a.getY());
    }

    @Test
    void selectedObjectFollowsTheUser() {
        model.steerSelected(Direction.UP);
        int startY = a.getY();
        model.update();
        assertEquals(startY - a.getSpeed(), a.getY());
    }

    @Test
    void unselectedObjectsKeepTheirOwnBehavior() {
        // C is not selected, so it keeps moving left by itself.
        int startX = c.getX();
        model.update();
        assertEquals(startX - c.getSpeed(), c.getX());
    }

    @Test
    void objectReturnsToItsOwnBehaviorAfterTab() {
        model.selectNext();          // A is no longer selected
        int startY = a.getY();
        model.update();
        assertEquals(startY + a.getSpeed(), a.getY()); // moving down on its own again
    }

    @Test
    void heldKeyIsNotCarriedToTheNextObject() {
        model.steerSelected(Direction.UP);
        model.selectNext();          // now C is selected
        int startY = c.getY();
        int startX = c.getX();
        model.update();
        assertEquals(startY, c.getY());
        assertEquals(startX, c.getX());
    }

    @Test
    void lastPressedKeyWins() {
        selectD();
        int startX = d.getX();
        int startY = d.getY();
        model.steerSelected(List.of(Direction.UP, Direction.RIGHT)); // RIGHT pressed last
        model.update();
        assertEquals(startX + d.getSpeed(), d.getX());
        assertEquals(startY, d.getY()); // no diagonal movement
        assertEquals(Direction.RIGHT, d.getDirection());
    }

    @Test
    void releasingTheNewestKeyFallsBackToTheOneBefore() {
        selectD();
        model.steerSelected(List.of(Direction.UP, Direction.RIGHT));
        model.update();
        model.steerSelected(List.of(Direction.UP)); // RIGHT released, UP still held
        int startY = d.getY();
        model.update();
        assertEquals(startY - d.getSpeed(), d.getY());
        assertEquals(Direction.UP, d.getDirection());
    }

    @Test
    void typeAIgnoresANewerSidewaysKey() {
        // Hold UP, then press RIGHT: RIGHT is newest but A can't go sideways.
        model.steerSelected(List.of(Direction.UP, Direction.RIGHT));
        int startX = a.getX();
        int startY = a.getY();
        model.update();
        assertEquals(startX, a.getX());
        assertEquals(startY - a.getSpeed(), a.getY());
        assertEquals(Direction.UP, a.getDirection());
    }

    @Test
    void typeACannotBeMovedSideways() {
        Direction before = a.getDirection();
        int startX = a.getX();
        int startY = a.getY();
        model.steerSelected(Direction.LEFT);
        model.update();
        assertEquals(startX, a.getX());
        assertEquals(startY, a.getY());
        assertEquals(before, a.getDirection());
    }

    @Test
    void typeCCannotBeMovedVertically() {
        model.selectNext(); // C
        int startY = c.getY();
        model.steerSelected(Direction.DOWN);
        model.update();
        assertEquals(startY, c.getY());
    }

    @Test
    void steeringListCannotBeChangedAfterItIsSent() {
        selectD();
        java.util.List<Direction> held = new java.util.ArrayList<>(List.of(Direction.UP));
        model.steerSelected(held);
        held.clear(); // the caller changes its own list afterwards
        int startY = d.getY();
        model.update();
        assertEquals(startY - d.getSpeed(), d.getY()); // the model kept its own copy
    }

    private void selectD() {
        model.selectNext();
        model.selectNext();
    }

    @Test
    void objectListCannotBeModifiedFromOutside() {
        assertThrows(UnsupportedOperationException.class,
                () -> model.getObjects().add(new Type_D_GameObject(0, 0)));
    }
}
