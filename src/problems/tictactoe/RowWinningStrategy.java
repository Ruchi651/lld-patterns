package problems.tictactoe;

public class RowWinningStrategy implements WinningStrategy{
    @Override
    public boolean isWinning(Board board, Symbol symbol, int row, int col) {
        Symbol[][] gameBoard = board.getBoard();
        for (int j = 0; j < gameBoard[0].length; j++) {
            if (gameBoard[row][j] != symbol) {
                return false;
            }
        }
        return true;
    }
}
