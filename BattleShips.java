
import java.util.Scanner;
/**
 * Write a description of class BattleShips here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BattleShips
{
    final int GRIDX = 10;
    final int GRIDY = 10;

    //Player 1 ship values
    //final int PLAYER1CARRIER = 5;
    //final int PLAYER1BATTLESHIP = 4;
    //final int PLAYER1DESTROYER = 3;
    //final int PLAYER1SUBMARINE = 3;

    //player 2 ship values 
   // final int PLAYER2CARRIER = 5;
    //final int PLAYER2BATTLESHIP = 4;
    //final int PLAYER2DESTROYER = 3;
    //final int PLAYER2SUBMARINE = 3;
      final int PLAYER1SHIP = 1;
       final int PLAYER2SHIP = 2;
    final int EMPTY = 0;

    private boolean gameOver = false;
    private int[][] grid;

    Scanner keyboard; 

    public BattleShips (){
        startgame();
        keyboard = new Scanner(System.in);
        int currentPlayer = 1;
        while (!gameOver) {
            System.out.println("Player " + currentPlayer + ", choose a column (1-7):");
            int GRIDX = keyboard.nextInt() - 1;

            System.out.println("Player 1 Grid:");
            printPlayer1Grid();
            System.out.println();
            System.out.println("Player 2 Grid:");
            printPlayer2Grid(); 

        }  
    }

    public void startgame(){
        System.out.println("Welcome to Battle ships");
        System.out.println("Player 1 select your ship placment.");
        System.out.println("Player 2 dont cheet (●'◡'●) ");
        grid = new int[GRIDX][GRIDY];
        for (int x = 0; x < GRIDX; x++) {
            for (int y = 0; y < GRIDY; y++) {
                grid[x][y] = EMPTY;
            }
        }

    }
    //public void shipPlacement(int currentPlayer){
     //   for(int i =0; i < PLAYER1CARRIER; i++){
     //       if (keyboard.nextInt() == PLAYER1CARRIER){
     //           System.out.print("[#]");
     //       }
     //   }
   // }

    //public void createBoard(){
    //  for (int x = 0; x < PLAYER1CARRIER ; x++) {
    //    for (int y = 0; y < PLAYER1CARRIER ; y++) {
    //  /       if (grid[x][y] == PLAYER1CARRIER)
    //System.out.print("X");

    //}
    //}
    //}

    public void printPlayer1Grid (){
        for(int x=0; x < GRIDX; x++ ){
            System.out.println();
            for(int y=0; y<GRIDY; y++ ){
                if (grid[x][y] == EMPTY){
                    System.out.print("[ ]");    
                }

            }

        }  
    }

    public void printPlayer2Grid (){
        for(int x=0; x<GRIDX; x++ ){
            System.out.println();
            for(int y=0; y<GRIDY; y++ ){
                if (grid[x][y] == EMPTY){
                    System.out.print("[ ]");    
                }

            }

        }  
    }

    public  void currentBoardsState(){

    }

    public void updateGrid(int currentPlayer,int GRIDX, int GRIDY){
        for (int x = GRIDX - 1; x >= 0; x--) {
            // if the position on the grid is empty then we can set the player token.
            //if (grid[x][y] == EMPTY) {

            // determine wich player is playing set the players toke and break out of the loop.
            //if (currentPlayer == 1 ){
            //grid[x][y] = PLAYER1TOKEN;
            //}else {
            // grid[x][y] = PLAYER2TOKEN;
            //}

            //Stops a single move from filling an intire collumn.
            break;
        }

    }
}

