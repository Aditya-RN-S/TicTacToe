package Tic_TacToe;

import java.util.Scanner;
public class TicTocToe {
    private char[][] board ;

    public TicTocToe(){
        board = new char[3][3];
    }

    public void start(){
        for (int row = 0; row< board.length ; row++){
            for (int col = 0 ; col<board[row].length;col++){
                board[row][col] = ' ';
            }
        }

        //creating player
        char player = 'X';
        boolean gameOver = false;//check
        Scanner sc =  new Scanner(System.in);
        while(!gameOver){
            printBoard(board);
            //taking input from user
            System.out.println("Player " + player + " enter : ");
            int row = sc.nextInt();
            int col = sc.nextInt();
            try{
                if ( board[row][col] ==' '){
                    board[row][col]= player;
                    gameOver = haveWon(player ,board);
                    if (gameOver){
                          System.out.println("Player "  + player + " have won.");
//                           return;
                    }else {
//                        if (player =='X'){
//                               player = 'O';
//                       }else {
//                          player = 'X';
//                         }
                    player = (player=='X') ? 'O':'X';
                }
            }else {

                System.out.println("Invalid move");
            }
            }catch (ArrayIndexOutOfBoundsException e){
                System.out.println("\n\n");
                System.out.println("enter valid index\n\n");
            }
        }
    }

    //winning code
    private static boolean haveWon(char player ,char [][] board){

        //checking all row
        for (int row = 0 ;row<board.length ; row++){
            if (board[row][0] == player && board[row][1] ==player&& board[row][2] ==player){
                return true;
            }
        }

        //checking all column
        for (int col = 0 ;col<board.length ; col++){
            if (board[0][col] == player && board[1][col] ==player&& board[2][col] ==player){
                return true;
            }
        }

        //diagonal checking
        if (board[0][0] == player && board[1][1] ==player&& board[2][2] ==player){
            return true;
        }
        if (board[0][2] == player && board[1][1] ==player&& board[2][0] ==player){
            return true;
        }

        return false;
    }
    private   static void printBoard(char [][] board){
        for (int row = 0; row< board.length ; row++){
            for (int col = 0 ; col<board[row].length;col++){
                System.out.print(board[row][col] + " | ");
            }
            System.out.println("\b\b");
        }
    }
}
