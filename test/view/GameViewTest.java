package view;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import model.GameModel;
import model.GameObject;
import model.Type_A_GameObject;
import model.Type_D_GameObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GameViewTest {

    private GameModel model;
    private GameView view;
    private GameObject a;
    private GameObject d;

    @BeforeEach
    void setUp() {
        model = new GameModel(800, 800);
        a = new Type_A_GameObject(100, 100);
        d = new Type_D_GameObject(500, 500);
        model.addObject(a);
        model.addObject(d);
        view = new GameView(model);
        view.setSize(800, 800);
    }

    private BufferedImage render() {
        BufferedImage image = new BufferedImage(800, 800, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();
        view.paint(g);
        g.dispose();
        return image;
    }

    private boolean isRed(BufferedImage image, int x, int y) {
        Color c = new Color(image.getRGB(x, y));
        return c.getRed() > 200 && c.getGreen() < 60 && c.getBlue() < 60;
    }

    private boolean hasHighlightAround(BufferedImage image, GameObject o) {
        int left = o.getX() - 3;
        int top = o.getY() - 3;
        int midX = o.getX() + o.getWidth() / 2;
        return isRed(image, left, o.getY() + o.getHeight() / 2) && isRed(image, midX, top);
    }

    @Test
    void preferredSizeMatchesTheWorld() {
        assertEquals(new Dimension(800, 800), view.getPreferredSize());
    }

    @Test
    void backgroundIsWhite() {
        BufferedImage image = render();
        assertEquals(Color.WHITE.getRGB(), image.getRGB(5, 5));
    }

    @Test
    void selectedObjectIsHighlighted() {
        BufferedImage image = render();
        assertTrue(hasHighlightAround(image, a));
        assertTrue(!hasHighlightAround(image, d));
    }

    @Test
    void highlightFollowsTheSelection() {
        model.selectNext();
        BufferedImage image = render();
        assertTrue(hasHighlightAround(image, d));
        assertTrue(!hasHighlightAround(image, a));
    }

    @Test
    void spritesAreDrawn() {
        BufferedImage image = render();
        int cx = d.getX() + d.getWidth() / 2;
        int cy = d.getY() + d.getHeight() / 2;
        assertTrue(image.getRGB(cx, cy) != Color.WHITE.getRGB());
    }
}
