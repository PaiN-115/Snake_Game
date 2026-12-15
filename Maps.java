public class Maps {

    // ===== THE MAP =====
    private static char[][] grid = new char [35][81];   //the map as a 2d grid of characters (35 rows, 81 columns)


    // ===== BUILD THE ROOM =====
    public static void buildRoom() {                                    //fills the grid. walls(#) on the edges and floor(.) everywhere else

        for (int row = 0; row < 35; row++) {                            //goes down the rows, 0 to 34

            for (int col = 0; col < 81; col++) {                        //goes across each row, 0 to 80

                if (row == 0 || row == 34 || col == 0 || col == 80) {   //if the spot is on an edge, its a wall

                    grid[row][col] = '#';                               //wall

                } else {

                    grid[row][col] = '.';                               //floor
                }
            }
        }
    }


    // ===== TURN THE GRID INTO TEXT =====
    public static String getRoom() {                                             //turns the grid into one string so the JTextArea can show it

        String room = "";                                                        //starts empty, we add one symbol at a time

        for (int row = 0; row < 35; row++) {                                     //every row
            for (int col = 0; col < 81; col++) {                                 //every spot in that row

                char piece = Snake.pieceAt(row, col);                            //ask Snake about this spot

                if (piece != ' ') {
                    room = room + piece;                                         //snake here, draw it
                }

                else if (row == PowerUps.foodRow && col == PowerUps.foodCol) {   //no snake, but is the food here?
                    room = room + '*';                                           //food here, draw it
                }

                else {
                    room = room + grid [row][col];                               //nothing on top, draw the map
                }
            }

            room = room + "\n";                                                  //end of each row
        }

        return room;                                                             //hands the finished map to main
    }


    // ===== WALL CHECK =====
    public static boolean isWall (int row, int col) {   //true if that spot is a wall

        return grid[row][col] == '#';
    }

}
