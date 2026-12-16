package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.Timer;
import model.Direction;
import model.GameModel;
import view.GameView;

/**
 * Runs the game loop and turns input into requests to the model (CONTROLLER).
 *
 * Every frame (timer tick):
 *   1. TAB pressed this frame?  -> model.selectNext()
 *   2. Held arrow keys          -> list in press order sent to model.steerSelected()
 *                                  (the model uses the newest allowed one)
 *   3. model.update(), then view.repaint()
 *   4. input.endFrame()
 *
 * Keyboard state lives in KeyboardInput, so this class only decides what
 * the keys MEAN for the game (single responsibility).
 * There is ONE controller for the whole game, not one per object.
 */
public class GameController implements ActionListener {

    private static final int TICK_MS = 25; // about 40 frames per second

    // Which key means which direction (shared constants, same index = same pair).
    private static final int[] ARROW_KEYS =
            { KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT };
    private static final Direction[] ARROW_DIRECTIONS =
            { Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT };

    private final GameModel model;
    private final GameView view;
    private final KeyboardInput input;
    private final Timer timer;

    // Arrow keys currently held, oldest press first, newest press last.
    private final List<Direction> heldArrows = new ArrayList<>();

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
        this.input = new KeyboardInput();
        this.timer = new Timer(TICK_MS, this);

        view.setFocusable(true);
        // Without this, Swing uses TAB to move keyboard focus between
        // components and the key event never reaches us.
        view.setFocusTraversalKeysEnabled(false);
        view.addKeyListener(input);
        view.addFocusListener(input);
    }

    public void start() {
        timer.start();
        // Key events only arrive while the panel has focus.
        view.requestFocusInWindow();
    }

    // ---------------------------------------------------------------
    // The game loop (runs every frame)
    // ---------------------------------------------------------------

    @Override
    public void actionPerformed(ActionEvent e) {
        if (input.wasPressedThisFrame(KeyEvent.VK_TAB)) {
            model.selectNext();
        }

        updateHeldArrows();
        model.steerSelected(heldArrows);
        model.update();
        view.repaint();

        input.endFrame();
    }

    /**
     * Keeps heldArrows in the order the keys were pressed:
     * - a key pressed THIS frame goes to the END (it is now the newest)
     * - a key that is no longer held is removed
     * So the last element is always "the last key pressed that's still down",
     * and releasing it automatically falls back to the next most recent one.
     */
    private void updateHeldArrows() {
        for (int i = 0; i < ARROW_KEYS.length; i++) {
            if (input.wasPressedThisFrame(ARROW_KEYS[i])) {
                heldArrows.remove(ARROW_DIRECTIONS[i]);
                heldArrows.add(ARROW_DIRECTIONS[i]);
            }
        }
        for (int i = 0; i < ARROW_KEYS.length; i++) {
            if (!input.isHeld(ARROW_KEYS[i])) {
                heldArrows.remove(ARROW_DIRECTIONS[i]);
            }
        }
    }
}
