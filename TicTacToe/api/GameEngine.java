package TicTacToe.api;


import TicTacToe.boards.TicTacToeBoard;
import TicTacToe.game.Board;
import TicTacToe.game.Cell;
import TicTacToe.game.GameResult;
import TicTacToe.game.Move;
import TicTacToe.game.Player;

public class GameEngine {
    public static void main(String[] args) {
        
    }

    public Board start(String type) {
        if(type.equals("TicTacToe")) {
            return new TicTacToeBoard();
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void move(Board board, Player player, Move move) {
        if (board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;

            board1.setCell(Move.getCell(), player.symbol());
        } else {
            throw new IllegalArgumentException();
        }
    }

    public GameResult isComplete(Board board) {
        if(board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;
            String firstChar = "-";

            boolean rowComplete = true;
            for (int i = 0; i < 3; i++) {
                firstChar = board1.getCell(i, 0);
                for(int j = 1; j < 3; j++) {
                    if(!(board1.getCell(i, j)).equals(firstChar)) {
                        rowComplete = false;
                        break;
                    }
                }

                if(rowComplete) {
                    break;
                }
            }

            if(rowComplete) {
                return new GameResult(true, firstChar);
            }

            boolean colComplete = true;
            for (int j = 0; j < 3; j++) {
                firstChar = board1.getCell(0, j);
                for(int i = 1; i < 3; i++) {
                    if((board1.getCell(i, j)).equals(firstChar)) {
                        colComplete = false;
                    }
                }

                if(colComplete) {
                    break;
                }
            }

            if(colComplete) {
                return new GameResult(true, firstChar);
            }

            boolean diagComplete = true;
            for (int i = 0; i < 3; i++) {
                firstChar = board1.getCell(0, 0);
                if(!(board1.getCell(i, i)).equals(firstChar)) {
                    diagComplete = false;
                }
            }

            if(diagComplete) {
                return new GameResult(true, firstChar);
            }

            boolean revDiagComplete = true;
            for (int i = 0; i < 3; i++) {
                firstChar = board1.getCell(0, 2);
                if(!(board1.getCell(i, 2 - i)).equals(firstChar)) {
                    revDiagComplete = false;
                }
            }

            if(revDiagComplete) {
                return new GameResult(true, firstChar);
            }

            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if(board1.getCell(i, j) != null) {
                        countOfFilledCells++;
                    }
                } 
            }

            if(countOfFilledCells == 9) {
                return new GameResult(true, "-");
            } else {
                return new GameResult(false, "-");
            }
        } else {
            return new GameResult(false, "-");
        }
    }

    public Move suggestMove(Player computer, Board board) {
        if (board instanceof TicTacToeBoard) {
            TicTacToeBoard board1 = (TicTacToeBoard) board;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board1.getCell(i, j) == null) {
                        return new Move(new Cell(i, j));
                    }
                }
            }

            throw new IllegalArgumentException();
        } else {
            throw new IllegalArgumentException();
        }
    }
}
