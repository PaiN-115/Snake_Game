import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.Timer;

public class SnakeGameBattlegrounds {

private static JTextArea BattleGrid = new JTextArea();


    public static void GameTick() {

        Snake.move();

        BattleGrid.setText(Maps.getRoom());







    }






public static void main (String [] args) {


JFrame frame = new JFrame("Snake Game Battlegrounds");  //makes the frame window  
frame.setSize (1000,1000);
frame.setLayout(null);
BattleGrid.setEditable(false);
frame.getContentPane().setBackground(Color.RED);     // makes the window frame RED
BattleGrid.setBackground(Color.BLACK);               //set JText area to color Black
BattleGrid.setForeground(Color.GREEN);               // set color of the font to green 
Maps.buildRoom();
Snake.startPL1();
BattleGrid.setFont(new Font ("Monospaced", Font.BOLD, 20)); //makes a new font and applies it
BattleGrid.setText(Maps.getRoom());                  //grabs map from the Maps class
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
BattleGrid.setBounds (02,02,980,955);
frame.add(BattleGrid);



frame.setVisible(true);

Timer gameTimer = new Timer (150, e -> GameTick());
gameTimer.start();

       }

}