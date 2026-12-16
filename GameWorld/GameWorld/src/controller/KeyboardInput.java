package controller;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

/**
 * Tracks the keyboard's state frame by frame (CONTROLLER helper).
 *
 * Swing reports keys as events whenever they happen. Games usually want to ask
 * questions once per frame instead, like Unity's Input.GetKey / GetKeyDown:
 *
 *   isHeld(key)               -> true every frame while the key is down
 *   wasPressedThisFrame(key)  -> true only on the ONE frame it went down
 *   wasReleasedThisFrame(key) -> true only on the ONE frame it came up
 *
 * The game loop must call endFrame() once at the end of every frame so the
 * "this frame" flags reset.
 *
 * Note: Swing key events and the Swing Timer both run on the same thread
 * (the Event Dispatch Thread), so no locking is needed here.
 */
public class KeyboardInput implements KeyListener, FocusListener {

    private final Set<Integer> held = new HashSet<>();
    private final Set<Integer> pressedThisFrame = new HashSet<>();
    private final Set<Integer> releasedThisFrame = new HashSet<>();

    // ---------------------------------------------------------------
    // Questions the game loop asks once per frame
    // ---------------------------------------------------------------

    public boolean isHeld(int keyCode) {
        return held.contains(keyCode);
    }

    public boolean wasPressedThisFrame(int keyCode) {
        return pressedThisFrame.contains(keyCode);
    }

    public boolean wasReleasedThisFrame(int keyCode) {
        return releasedThisFrame.contains(keyCode);
    }

    /** Call at the end of every frame: "this frame" events are now in the past. */
    public void endFrame() {
        pressedThisFrame.clear();
        releasedThisFrame.clear();
    }

    // ---------------------------------------------------------------
    // KeyListener: Swing calls these when keys change
    // ---------------------------------------------------------------

    @Override
    public void keyPressed(KeyEvent e) {
        // Holding a key makes the OS send keyPressed over and over (auto-repeat).
        // Set.add returns false if the key was ALREADY held, so repeats are
        // ignored and "pressed this frame" only fires on the real first press.
        if (held.add(e.getKeyCode())) {
            pressedThisFrame.add(e.getKeyCode());
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (held.remove(e.getKeyCode())) {
            releasedThisFrame.add(e.getKeyCode());
        }
        // A quick tap can press AND release inside one frame. The key is in
        // pressedThisFrame but not held, so the press is still detected.
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // not used: this is for typed characters, not physical keys
    }

    // ---------------------------------------------------------------
    // FocusListener: avoid "stuck" keys
    // ---------------------------------------------------------------

    @Override
    public void focusGained(FocusEvent e) {
        // nothing to do
    }

    /**
     * If the window loses focus while a key is held (e.g. you alt-tab away),
     * the release event goes to the other window and we never hear it.
     * Forget everything so the object doesn't keep moving on its own.
     */
    @Override
    public void focusLost(FocusEvent e) {
        held.clear();
        pressedThisFrame.clear();
        releasedThisFrame.clear();
    }
}
