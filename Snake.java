public class Snake {

public static int[] bodyRow  = new int [500];
public static int[] bodyCol  = new int [500];
public static int length = 3;
public static int dirRow = 0;
public static int dirCol = 1;




public static void move() {

    for(int i = length - 1; i > 0; i-- )    {

        bodyRow[i] = bodyRow[i - 1];
        bodyCol[i] = bodyCol[i - 1];
    }

    bodyRow[0] = bodyRow[0] + dirRow;
    bodyCol[0] = bodyCol[0] + dirCol;

}





















    public static void startPL1() {     //Starting possition for snake player 1 

        Snake.bodyRow[0] = 17;
        Snake.bodyCol[0] = 40; 

        Snake.bodyRow[1] = 17;
        Snake.bodyCol[1] = 39; 

        Snake.bodyRow[2] = 17;
        Snake.bodyCol[2] = 38; 

    }




    public static char pieceAt (int row, int col) {

        for (int i = 0; i < length; i++) {

            if ( row == bodyRow[i] && col == bodyCol[i] ) {

                if (i == 0){

                    return '@';



                }

                else        

                    return 'o';

            }



        }


        return ' ';
    }













}