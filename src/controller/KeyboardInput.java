package controller;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Set;

public class KeyboardInput implements KeyListener, FocusListener {

    private final Set<Integer> held = new HashSet<>();
    private final Set<Integer> pressedThisFrame = new HashSet<>();
    private final Set<Integer> releasedThisFrame = new HashSet<>();

    public boolean isHeld(int keyCode) {
        return held.contains(keyCode);
    }

    public boolean wasPressedThisFrame(int keyCode) {
        return pressedThisFrame.contains(keyCode);
    }

    public boolean wasReleasedThisFrame(int keyCode) {
        return releasedThisFrame.contains(keyCode);
    }

    public void endFrame() {
        pressedThisFrame.clear();
        releasedThisFrame.clear();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (held.add(e.getKeyCode())) {
            pressedThisFrame.add(e.getKeyCode());
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (held.remove(e.getKeyCode())) {
            releasedThisFrame.add(e.getKeyCode());
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void focusGained(FocusEvent e) {
    }

    @Override
    public void focusLost(FocusEvent e) {
        held.clear();
        pressedThisFrame.clear();
        releasedThisFrame.clear();
    }
}
