package TicTacToe;
public class Main {
    public static void main(String[] args) {
        
    }

    public Board start() {
        return new Board();
    }

    public void move(Board board, Player player, Move move) {

    }

    public GameResult isComplete(Board board) {
        if(board instanceof TikTacToeBoard) {
            TikTacToeBoard board1 = (TikTacToeBoard) board;
            String firstChar = "-";

            boolean rowComplete = true;
            for (int i = 0; i < 3; i++) {
                firstChar = board1.cells[i][0];
                for(int j = 1; j < 3; j++) {
                    if(!board1.cells[i][i].equals(firstChar)) {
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
                firstChar = board1.cells[0][j];
                for(int i = 1; i < 3; i++) {
                    if(!board1.cells[i][j].equals(firstChar)) {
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
                firstChar = board1.cells[0][0];
                if(!board1.cells[i][i].equals(firstChar)) {
                    diagComplete = false;
                }
            }

            if(diagComplete) {
                return new GameResult(true, firstChar);
            }

            boolean revDiagComplete = true;
            for (int i = 0; i < 3; i++) {
                firstChar = board1.cells[0][2];
                if(!board1.cells[i][2 - i].equals(firstChar)) {
                    revDiagComplete = false;
                }
            }

            if(revDiagComplete) {
                return new GameResult(true, firstChar);
            }

            int countOfFilledCells = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if(board1.cells[i][j] != null) {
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
}

class Board {

}

class TikTacToeBoard extends Board {
    String cells[][] = new String[3][3];
}

class Player {

}

class Move {

}

class GameResult {
    boolean isOver;
    String winner;

    public GameResult(boolean isOver, String winner) {
        this.isOver = isOver;
        this.winner = winner;
    }
}