# Software Engineering Project 2: Game World (CS 341 Final Project)

Four animated game objects in a Swing window, built with Model-View-Controller.
TAB moves the red highlight to the next object, and the highlighted object
follows the arrow keys.

## Opening it in Eclipse

1. File → Import → General → **Existing Projects into Workspace**
2. Choose this repository folder (the one containing `.project`) → Finish
3. Run `src/app/MyMain.java` (right-click → Run As → Java Application)
4. Run the tests: right-click the `test` folder → Run As → JUnit Test

The program loads images from `images/` relative to the working directory,
which in Eclipse is the project folder by default. If you see
"Could not load images/...", check the working directory in the Run Configuration.

## Layout

```
src/
  app/        MyMain               creates the model, then the view and controller, and wires them together
  model/      GameModel            the object list, the selection (TAB), one tick of the game
              GameObject           abstract parent: position, speed, direction, images
              Type_A..D_GameObject each type's speed, allowed directions, art and default movement
              GameObjectMovement   static movement helpers that keep objects on screen
              Direction            enum: UP, DOWN, LEFT, RIGHT, NONE
  model/movement/
              MovementBehavior     the Strategy interface: move(object, worldW, worldH)
              BounceMovement       A and C: move, turn around at an edge
              WanderMovement       B: move, turn clockwise at an edge or every ~1.25 s
              StationaryMovement   D: stay put
              UserControlledMovement  selected object: last arrow key pressed wins
  view/       GameView             draws the model and the highlight box
  controller/ GameController       game loop: TAB → select next; held arrows → model
              KeyboardInput        per-frame key state: held / pressed this frame / released
test/
  model/      GameModelTest, GameObjectTest, GameObjectMovementTest, DirectionTest, StrategyTest
  model/movement/  MovementStrategiesTest
  view/       GameViewTest
  controller/ GameControllerTest, KeyboardInputTest      (74 JUnit 5 tests in total)
images/       the provided sprites (unchanged)
```

## Design steps

- [x] **Step 1:** no statics. The list and selection are fields of one `GameModel`, passed in by constructor.
- [x] **Step 2:** the controller tells the model what happened, and objects never ask "am I selected?"
- [x] **Step 3:** movement as a swappable `MovementBehavior` (Strategy pattern); TAB swaps strategies
- [x] **Step 4:** each type lists its allowed directions; user input outside them is ignored
- [x] **Input:** last arrow key pressed wins (no diagonals); TAB detected once per press
- [ ] **Step 5:** polish (images in the view? second pattern? final UML)


## Known quirk in the provided art

The provided `_Left.png` images point **right**, and the `_Right.png` images point **left**
(up and down are correct). The Type B, C and D constructors swap them so each sprite
faces the way it's moving.
