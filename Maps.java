public class Maps {


private static char[][] grid = new char [35][81];                         //the maps as a 2d grid of characters

public static void buildRoom(){                                           //fills the grid. walls(#) on the edges and floors(.) everywhere else 


        for (int row =0; row < 35; row++) {                               //starts a counter that starts at zero.35 is the outer bound for the row

            for (int col = 0; col < 81; col++){                           //starts a ounter thats starts at zero. 81 is the bound limit for the column

                if (row == 0 ||row == 34 || col == 0 || col == 80) {      //if the spot is on an edge, its a wall


                    grid[row][col] = '#';                                 //assigned character for wall

                } else {

                    grid[row][col] = '.';                                 //assigned character for floor 


                }

            }

        }

}




public static String getRoom() {                                            //turns the grid into one string so the JTextarea can show it 

    String room = "";
    for(int row = 0; row < 35; row++ ) {
        for (int col = 0; col < 81; col++) {
            char piece = Snake.pieceAt(row,col); //ask Snake about this spot
             if (piece != ' ') {
            room = room + piece;                    // Snake here, draw it
        }
        
        else {
            room = room + grid [row][col];          //no snake, draw the map
        }
    }

    room = room + "\n";                             //end of each row

        }
        

    return room;                                                            //hands the finish map to main

    
}


public static boolean isWall (int row, int col) {

    return grid[row][col] == '#';

}















}