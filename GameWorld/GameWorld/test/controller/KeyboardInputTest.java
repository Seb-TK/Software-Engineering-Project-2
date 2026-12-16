package controller;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Tests for frame-based key detection (held vs. pressed this frame). */
class KeyboardInputTest {

    private KeyboardInput input;
    private JPanel source; // KeyEvents need a component to come "from"

    @BeforeEach
    void setUp() {
        input = new KeyboardInput();
        source = new JPanel();
    }

    private void press(int code) {
        input.keyPressed(new KeyEvent(source, KeyEvent.KEY_PRESSED, 0, 0, code, KeyEvent.CHAR_UNDEFINED));
    }

    private void release(int code) {
        input.keyReleased(new KeyEvent(source, KeyEvent.KEY_RELEASED, 0, 0, code, KeyEvent.CHAR_UNDEFINED));
    }

    @Test
    void pressIsDetectedOnTheFirstFrameOnly() {
        press(KeyEvent.VK_TAB);
        assertTrue(input.wasPressedThisFrame(KeyEvent.VK_TAB));
        input.endFrame();
        assertFalse(input.wasPressedThisFrame(KeyEvent.VK_TAB));
        assertTrue(input.isHeld(KeyEvent.VK_TAB));
    }

    @Test
    void autoRepeatDoesNotCountAsANewPress() {
        press(KeyEvent.VK_TAB);
        input.endFrame();
        press(KeyEvent.VK_TAB); // the OS repeating the held key
        assertFalse(input.wasPressedThisFrame(KeyEvent.VK_TAB));
    }

    @Test
    void quickTapInsideOneFrameIsStillDetected() {
        press(KeyEvent.VK_TAB);
        release(KeyEvent.VK_TAB);
        assertTrue(input.wasPressedThisFrame(KeyEvent.VK_TAB));
        assertFalse(input.isHeld(KeyEvent.VK_TAB));
    }

    @Test
    void releaseIsDetectedOnItsFrame() {
        press(KeyEvent.VK_UP);
        input.endFrame();
        release(KeyEvent.VK_UP);
        assertTrue(input.wasReleasedThisFrame(KeyEvent.VK_UP));
        assertFalse(input.isHeld(KeyEvent.VK_UP));
        input.endFrame();
        assertFalse(input.wasReleasedThisFrame(KeyEvent.VK_UP));
    }

    @Test
    void pressingAgainAfterReleaseCountsAsANewPress() {
        press(KeyEvent.VK_TAB);
        release(KeyEvent.VK_TAB);
        input.endFrame();
        press(KeyEvent.VK_TAB);
        assertTrue(input.wasPressedThisFrame(KeyEvent.VK_TAB));
    }

    @Test
    void losingFocusForgetsHeldKeys() {
        press(KeyEvent.VK_LEFT);
        input.focusLost(null);
        assertFalse(input.isHeld(KeyEvent.VK_LEFT));
    }
}
