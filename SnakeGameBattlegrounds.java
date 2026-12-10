import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class SnakeGameBattlegrounds {

private static JTextArea BattleGrid = new JTextArea();















public static void main (String [] args) {


JFrame frame = new JFrame("Snake Game Battlegrounds");  //makes the frame window  
frame.setSize (1000,1000);
frame.setLayout(null);
frame.getContentPane().setBackground(Color.BLACK);     // makes the window dark
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  
BattleGrid.setBounds (02,02,980,955);
frame.add(BattleGrid);

















frame.setVisible(true);

                         }

}