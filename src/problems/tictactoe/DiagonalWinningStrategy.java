package problems.tictactoe;

public class DiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinning(Board board, Symbol symbol, int row, int col) {
        Symbol[][] gameBoard = board.getBoard();
        int n = gameBoard.length;

        // Check the main diagonal
        if (row == col) {
            for (int i = 0; i < n; i++) {
                if (gameBoard[i][i] != symbol) {
                    return false;
                }
            }
            return true;
        }

        // Check the anti-diagonal
        if (row + col == n - 1) {
            for (int i = 0; i < n; i++) {
                if (gameBoard[i][n - 1 - i] != symbol) {
                    return false;
                }
            }
            return true;
        }

        return false;
    }
    
}
