package problems.tictactoe;

public interface WinningStrategy {
    public boolean isWinning(Board board, Symbol symbol, int row, int col);
}
