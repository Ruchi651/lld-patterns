package problems.tictactoe;

public interface Player {
    Symbol getSymbol();
    String getName();
    boolean makeMove(Board board, int row, int col);
}
