import java.util.Scanner;

import TicTacToe.api.GameEngine;
import TicTacToe.game.Board;
import TicTacToe.game.Cell;
import TicTacToe.game.Move;
import TicTacToe.game.Player;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        GameEngine gameEngine = new GameEngine();
        Board board = gameEngine.start("TicTacToe");

        // make moves
        while (!gameEngine.isComplete(board).isOver()) {
            Player computer = new Player("0");
            Player opponent = new Player("X");
            
            System.out.println("Make your move!");
            int row = sc.nextInt();
            int col = sc.nextInt();

            Move oppMove = new Move(new Cell(row, col));
            gameEngine.move(board, opponent, oppMove);

            if(!gameEngine.isComplete(board).isOver()) {
                Move computerMove = gameEngine.suggestMove(computer, board);
                gameEngine.move(board, computer, computerMove);
            }
        }

        System.out.println("GameResult: " + gameEngine.isComplete(board));
         
    }
}
