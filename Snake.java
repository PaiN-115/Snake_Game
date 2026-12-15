public class Snake {

    // ===== SNAKE PARTS (parallel arrays, same locker number = same body piece) =====
    public static int[] bodyRow = new int [500];   //row of each piece, [0] is the head
    public static int[] bodyCol = new int [500];   //column of each piece, [0] is the head
    public static int length    = 3;               //how many pieces the snake has right now
    public static int dirRow    = 0;               //rows to move each step (-1 up, 1 down)
    public static int dirCol    = 1;               //columns to move each step (-1 left, 1 right)


    // ===== MOVE ONE STEP =====
    public static void move() {

        for (int i = length - 1; i > 0; i--) {   //start at the tail, go toward the head

            bodyRow[i] = bodyRow[i - 1];         //each piece takes the spot of the piece in front of it
            bodyCol[i] = bodyCol[i - 1];
        }

        bodyRow[0] = bodyRow[0] + dirRow;        //then the head steps in its direction
        bodyCol[0] = bodyCol[0] + dirCol;
    }


    // ===== STARTING SPOT =====
    public static void startPL1() {   //starting position for snake player 1

        Snake.bodyRow[0] = 17;        //head
        Snake.bodyCol[0] = 40;

        Snake.bodyRow[1] = 17;        //body
        Snake.bodyCol[1] = 39;

        Snake.bodyRow[2] = 17;        //body
        Snake.bodyCol[2] = 38;
    }


    // ===== IS THERE A SNAKE PIECE HERE? =====
    public static char pieceAt (int row, int col) {         //Maps asks this for every spot

        for (int i = 0; i < length; i++) {                  //check every piece

            if (row == bodyRow[i] && col == bodyCol[i]) {   //this piece is on that spot

                if (i == 0) {
                    return '@';                             //locker 0 is the head
                }
                else
                    return 'o';                             //everything else is body
            }
        }

        return ' ';                                         //no snake here
    }


    // ===== GROW BY ONE PIECE (after eating food) =====
    public static void grow() {

        bodyRow[length] = bodyRow[length -1];   //copy the tail into the next empty locker
        bodyCol[length] = bodyCol[length -1];
        length++;                               //now that locker counts as part of the snake
    }


    // ===== DID THE HEAD HIT ITS OWN BODY? =====
    public static boolean hitSelf() {                                                            //true if the head is on top of a body piece

        for (int i = 1; i < length; i++) {                                                       //start at 1, locker 0 is the head itself

            if(Snake.bodyRow[0] == Snake.bodyRow[i] && Snake.bodyCol[0] == Snake.bodyCol[i]) {   //head and this piece are on the same spot

                return true;                                                                     //ouch, hit yourself
            }
        }

        return false;                                                                            //checked every piece, no hit
    }

}
