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

public class GameController implements ActionListener {

    private static final int TICK_MS = 25;

    private static final int[] ARROW_KEYS =
            { KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT };
    private static final Direction[] ARROW_DIRECTIONS =
            { Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT };

    private final GameModel model;
    private final GameView view;
    private final KeyboardInput input;
    private final Timer timer;

    private final List<Direction> heldArrows = new ArrayList<>();

    public GameController(GameModel model, GameView view) {
        this.model = model;
        this.view = view;
        this.input = new KeyboardInput();
        this.timer = new Timer(TICK_MS, this);

        view.setFocusable(true);
        view.setFocusTraversalKeysEnabled(false);
        view.addKeyListener(input);
        view.addFocusListener(input);
    }

    public void start() {
        timer.start();
        view.requestFocusInWindow();
    }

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
