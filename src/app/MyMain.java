package app;

import controller.GameController;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import model.GameModel;
import model.Type_A_GameObject;
import model.Type_B_GameObject;
import model.Type_C_GameObject;
import model.Type_D_GameObject;
import view.GameView;

public class MyMain {

    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 800;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MyMain::createAndShow);
    }

    private static void createAndShow() {
        GameModel model = new GameModel(WORLD_WIDTH, WORLD_HEIGHT);
        model.addObject(new Type_A_GameObject(550, 60));
        model.addObject(new Type_B_GameObject(80, 220));
        model.addObject(new Type_C_GameObject(250, 400));
        model.addObject(new Type_D_GameObject(400, 580));

        GameView view = new GameView(model);
        JFrame frame = new JFrame("Game World");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        GameController controller = new GameController(model, view);
        controller.start();
    }
}
