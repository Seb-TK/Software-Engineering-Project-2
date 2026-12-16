package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import javax.swing.JPanel;
import model.GameModel;
import model.GameObject;

public class GameView extends JPanel {

    private static final long serialVersionUID = 1L;
    private static final Color HIGHLIGHT = Color.RED;
    private static final int HIGHLIGHT_PADDING = 3;

    private final GameModel model;

    public GameView(GameModel model) {
        this.model = model;
        setPreferredSize(new Dimension(model.getWidth(), model.getHeight()));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        GameObject selected = model.getSelected();
        for (GameObject o : model.getObjects()) {
            o.getImage().paintIcon(this, g, o.getX(), o.getY());

            if (o == selected) {
                g.setColor(HIGHLIGHT);
                g.drawRect(o.getX() - HIGHLIGHT_PADDING,
                           o.getY() - HIGHLIGHT_PADDING,
                           o.getWidth() + 2 * HIGHLIGHT_PADDING,
                           o.getHeight() + 2 * HIGHLIGHT_PADDING);
            }
        }
    }
}
