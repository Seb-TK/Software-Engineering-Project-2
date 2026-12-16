package controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import model.GameModel;
import model.GameObject;
import model.Type_A_GameObject;
import model.Type_D_GameObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameView;

class GameControllerTest {

    private GameModel model;
    private GameView view;
    private GameController controller;
    private KeyListener keys;
    private GameObject a;
    private GameObject d;

    @BeforeEach
    void setUp() {
        model = new GameModel(800, 800);
        a = new Type_A_GameObject(300, 300);
        d = new Type_D_GameObject(400, 400);
        model.addObject(a);
        model.addObject(d);
        view = new GameView(model);
        controller = new GameController(model, view);
        keys = view.getKeyListeners()[0];
    }

    private void press(int code) {
        keys.keyPressed(new KeyEvent(view, KeyEvent.KEY_PRESSED, 0, 0, code, KeyEvent.CHAR_UNDEFINED));
    }

    private void release(int code) {
        keys.keyReleased(new KeyEvent(view, KeyEvent.KEY_RELEASED, 0, 0, code, KeyEvent.CHAR_UNDEFINED));
    }

    private void tick() {
        controller.actionPerformed(null);
    }

    @Test
    void controllerListensToTheView() {
        assertEquals(1, view.getKeyListeners().length);
    }

    @Test
    void tabSelectsTheNextObject() {
        press(KeyEvent.VK_TAB);
        tick();
        assertSame(d, model.getSelected());
    }

    @Test
    void holdingTabOnlySwitchesOnce() {
        press(KeyEvent.VK_TAB);
        tick();
        press(KeyEvent.VK_TAB);
        tick();
        press(KeyEvent.VK_TAB);
        tick();
        assertSame(d, model.getSelected());
    }

    @Test
    void tappingTabTwiceSwitchesTwice() {
        press(KeyEvent.VK_TAB);
        release(KeyEvent.VK_TAB);
        tick();
        press(KeyEvent.VK_TAB);
        release(KeyEvent.VK_TAB);
        tick();
        assertSame(a, model.getSelected());
    }

    @Test
    void heldArrowMovesTheSelectedObjectEveryTick() {
        press(KeyEvent.VK_UP);
        tick();
        tick();
        assertEquals(300 - 2 * a.getSpeed(), a.getY());
    }

    @Test
    void releasingTheArrowStopsTheObject() {
        press(KeyEvent.VK_UP);
        tick();
        release(KeyEvent.VK_UP);
        int y = a.getY();
        tick();
        assertEquals(y, a.getY());
    }

    @Test
    void lastPressedArrowWinsAndReleasingItFallsBack() {
        press(KeyEvent.VK_TAB);
        release(KeyEvent.VK_TAB);
        tick();
        press(KeyEvent.VK_UP);
        tick();
        press(KeyEvent.VK_RIGHT);
        int x = d.getX();
        int y = d.getY();
        tick();
        assertEquals(x + d.getSpeed(), d.getX());
        assertEquals(y, d.getY());
        release(KeyEvent.VK_RIGHT);
        tick();
        assertEquals(y - d.getSpeed(), d.getY());
    }

    @Test
    void sidewaysKeysDoNotMoveTypeA() {
        press(KeyEvent.VK_LEFT);
        tick();
        assertEquals(300, a.getX());
        assertEquals(300, a.getY());
    }

    @Test
    void otherKeysAreIgnored() {
        press(KeyEvent.VK_SPACE);
        tick();
        assertSame(a, model.getSelected());
        assertEquals(300, a.getY());
    }

    @Test
    void losingFocusStopsMovement() {
        press(KeyEvent.VK_UP);
        tick();
        for (FocusListener f : view.getFocusListeners()) {
            if (f instanceof KeyboardInput) {
                f.focusLost(null);
            }
        }
        int y = a.getY();
        tick();
        assertEquals(y, a.getY());
    }
}
