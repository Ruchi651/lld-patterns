package problems.tictactoe;

public class ColumnWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinning(Board board, Symbol symbol, int row, int col) {
        Symbol[][] gameBoard = board.getBoard();
        for (int i = 0; i < gameBoard.length; i++) {
            if (gameBoard[i][col] != symbol) {
                return false;
            }
        }
        return true;
    }
    
}
