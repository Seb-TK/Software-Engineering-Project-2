package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import model.movement.BounceMovement;
import model.movement.MovementBehavior;
import model.movement.StationaryMovement;
import model.movement.UserControlledMovement;
import model.movement.WanderMovement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests for the Strategy pattern: each type's movement, and swapping on TAB. */
class StrategyTest {

    private GameModel model;
    private GameObject a;
    private GameObject b;
    private GameObject c;
    private GameObject d;

    @BeforeEach
    void setUp() {
        model = new GameModel(800, 800);
        a = new Type_A_GameObject(300, 300);
        b = new Type_B_GameObject(300, 100);
        c = new Type_C_GameObject(300, 500);
        d = new Type_D_GameObject(100, 100);
        model.addObject(a);
        model.addObject(b);
        model.addObject(c);
        model.addObject(d);
    }

    @Test
    void eachTypeStartsWithItsOwnStrategy() {
        // A is selected at launch, so check the others directly.
        assertTrue(b.getMovement() instanceof WanderMovement);
        assertTrue(c.getMovement() instanceof BounceMovement);
        assertTrue(d.getMovement() instanceof StationaryMovement);
    }

    @Test
    void firstObjectStartsUserControlled() {
        assertTrue(a.getMovement() instanceof UserControlledMovement);
    }

    @Test
    void tabSwapsUserControlToTheNextObject() {
        model.selectNext();
        assertTrue(b.getMovement() instanceof UserControlledMovement);
        assertTrue(a.getMovement() instanceof BounceMovement); // A got its own back
    }

    @Test
    void onlyOneObjectIsUserControlledAtATime() {
        for (int presses = 0; presses < 9; presses++) {
            model.selectNext();
            int userControlled = 0;
            for (GameObject o : model.getObjects()) {
                if (o.getMovement() instanceof UserControlledMovement) {
                    userControlled++;
                }
            }
            assertEquals(1, userControlled);
        }
    }

    @Test
    void deselectedObjectGetsTheSameStrategyObjectBack() {
        MovementBehavior bOwnMovement = b.getMovement(); // B's WanderMovement
        model.selectNext();          // B selected: user control swapped in
        model.selectNext();          // B deselected
        assertSame(bOwnMovement, b.getMovement()); // the SAME object, so its tick counter is kept
    }

    @Test
    void bounceMovesTypeAVerticallyAndTypeCHorizontally() {
        GameObject freeA = new Type_A_GameObject(300, 300);
        GameObject freeC = new Type_C_GameObject(300, 300);
        freeA.update(800, 800);
        freeC.update(800, 800);
        assertEquals(300, freeA.getX());
        assertEquals(300 + freeA.getSpeed(), freeA.getY()); // starts moving down
        assertEquals(300, freeC.getY());
        assertEquals(300 - freeC.getSpeed(), freeC.getX()); // starts moving left
    }

    @Test
    void userControlledStrategyMovesTheSelectedObject() {
        model.steerSelected(Direction.UP);
        int startY = a.getY();
        model.update();
        assertEquals(startY - a.getSpeed(), a.getY());
    }
}
