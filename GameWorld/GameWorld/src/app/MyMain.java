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

/**
 * Entry point: builds the model, view and controller and wires them together.
 *
 * This is the "one shared model, passed in" idea from step 1:
 * ONE GameModel is created here and handed to both the view and the
 * controller through their constructors. No statics needed.
 */
public class MyMain {

    private static final int WORLD_WIDTH = 800;
    private static final int WORLD_HEIGHT = 800;

    public static void main(String[] args) {
        // Swing should be set up on its own thread (the Event Dispatch Thread).
        SwingUtilities.invokeLater(MyMain::createAndShow);
    }

    private static void createAndShow() {
        // 1. Model
        GameModel model = new GameModel(WORLD_WIDTH, WORLD_HEIGHT);
        model.addObject(new Type_A_GameObject(550, 60));   // first added = selected at launch
        model.addObject(new Type_B_GameObject(80, 220));
        model.addObject(new Type_C_GameObject(250, 400));
        model.addObject(new Type_D_GameObject(400, 580));

        // 2. View
        GameView view = new GameView(model);
        JFrame frame = new JFrame("Game World");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(view);
        frame.pack();                       // size the window to the view's preferred size
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);  // center on screen
        frame.setVisible(true);

        // 3. Controller
        GameController controller = new GameController(model, view);
        controller.start();
    }
}
