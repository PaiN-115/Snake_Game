import java.util.Random;   //lets us pick random numbers

public class PowerUps {

    // ===== FOOD SPOT =====
    public static int foodRow;   //row the food is on
    public static int foodCol;   //column the food is on


    // ===== DROP FOOD IN A RANDOM SPOT =====
    public static void spawnFood() {       //picks a new spot for the food (*)

        Random rand = new Random();        //the dice

        foodRow = rand.nextInt(33) + 1 ;   //row 1 to 33, never on the top or bottom wall
        foodCol = rand.nextInt(79) + 1 ;   //column 1 to 79, never on the side walls
    }

}
