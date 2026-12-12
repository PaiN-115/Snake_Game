public class Maps {


private static char[][] grid = new char [35][81];                         //the maps as a 2d grid of characters

public static void buildRoom(){                                           //fills the grin. walls(#) on the edges and floors(.) everywhere else 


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
            room = room + grid[row][col];                                   //adds on symbol/char at a time
            
        }
        room = room + "\n";                                                 // \n = new line at the end of each row

    }

    return room;                                                            //hands the finish map to main

    
}



















}