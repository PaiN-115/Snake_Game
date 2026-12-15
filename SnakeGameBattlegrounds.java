import java.awt.*;              //colors and fonts
import java.awt.event.*;        //key presses
import javax.swing.JFrame;      //the window
import javax.swing.JTextArea;   //the text box the map is drawn in
import javax.swing.Timer;       //the clock that moves the snake

public class SnakeGameBattlegrounds {

    // ===== GAME PARTS (made here so every method can reach them) =====
    private static JTextArea BattleGrid = new JTextArea();   //the box that shows the map
    private static Timer gameTimer;                          //the clock, gets filled in main
    private static int score = 0;                            //how many foods the snake ate


    // ===== ONE GAME TICK (runs every time the timer clicks) =====
    public static void GameTick() {

        Snake.move();                                                                         //move the snake one step

        if (Maps.isWall(Snake.bodyRow[0], Snake.bodyCol[0]) || Snake.hitSelf()) {             //did the head hit a wall OR its own body?

            gameTimer.stop();                                                                 //stop the clock, snake freezes
            BattleGrid.setText("Game Over! Score: " + score);                                 //show the game over message with the score
            return;                                                                           //leave early so the map doesnt draw over it
        }

        if (Snake.bodyRow[0] == PowerUps.foodRow && Snake.bodyCol[0] == PowerUps.foodCol) {   //is the head on the food?

            Snake.grow();                                                                     //snake gets one piece longer
            score++;                                                                          //plus 1 point
            PowerUps.spawnFood();                                                             //new food somewhere else
        }

        BattleGrid.setText(Maps.getRoom());                                                   //redraw the map with the snake in its new spot
    }


    // ===== ARROW KEYS (change the snake's direction) =====
    public static void ArrowPressed(KeyEvent e) {

        if (e.getKeyCode() == KeyEvent.VK_UP    && Snake.dirRow !=  1) {   //up, but not if going down
            Snake.dirRow = -1;
            Snake.dirCol =  0;
        }

        if (e.getKeyCode() == KeyEvent.VK_DOWN  && Snake.dirRow != -1) {   //down, but not if going up
            Snake.dirRow =  1;
            Snake.dirCol =  0;
        }

        if (e.getKeyCode() == KeyEvent.VK_LEFT  && Snake.dirCol !=  1) {   //left, but not if going right
            Snake.dirRow =  0;
            Snake.dirCol = -1;
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT && Snake.dirCol != -1) {   //right, but not if going left
            Snake.dirRow =  0;
            Snake.dirCol =  1;
        }
    }


    public static void main (String [] args) {

        // ===== WINDOW =====
        JFrame frame = new JFrame("Snake Game Battlegrounds");   //makes the frame window
        frame.setSize                            (1000, 1000);   //width, height
        frame.setLayout                                (null);   //no layout manager, we place things ourselves

        // ===== MAP BOX LOOK =====
        BattleGrid.setEditable                  (false);   //cant click in and type over the map
        frame.getContentPane().setBackground(Color.RED);   //makes the window frame RED
        BattleGrid.setBackground          (Color.BLACK);   //map box background is black
        BattleGrid.setForeground          (Color.GREEN);   //symbols are green

        // ===== SET UP THE GAME =====
        Maps.buildRoom();                                             //fill the grid with walls and floor
        Snake.startPL1();                                             //put the snake at its starting spot
        PowerUps.spawnFood();                                         //drop the first food (*) on the map
        BattleGrid.setFont(new Font ("Monospaced", Font.BOLD, 20));   //same width letters so the grid lines up
        BattleGrid.setText                        (Maps.getRoom());   //grabs map from the Maps class
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);         //closing the window ends the program
        BattleGrid.setBounds                    (02, 02, 980, 955);   //x, y, width, height of the map box
        frame.add                                     (BattleGrid);   //adds the map box to the window

        frame.setVisible                                    (true);   //show the window (last, after everything is added)

        // ===== KEYS =====
        BattleGrid.addKeyListener(new KeyAdapter() {                  //listens for key presses on the map box
            public void keyPressed(KeyEvent e) { ArrowPressed(e); }   //java calls this, we pass it to ArrowPressed
        });

        // ===== GAME CLOCK =====
        gameTimer = new Timer (150, e -> GameTick());   //every 150 ms run GameTick
        gameTimer.start();                              //start the clock
    }

}
