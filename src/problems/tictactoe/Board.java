package problems.tictactoe;

public class Board {
    private Symbol[][] board;
    public static volatile Board instance;
    
    public Board(int rows, int cols) {
        this.board = new Symbol[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                board[i][j] = Symbol.EMPTY;
            }
        }
    }

    public Symbol[][] getBoard() {
        return board;
    }

    public static Board getInstance(int rows, int cols) {
        if (instance == null) {
            synchronized (Board.class) {
                if (instance == null) {
                    instance = new Board(rows, cols);
                }
            }
        }
        return instance;
    }

    public boolean placeSymbol(int row, int col, Symbol symbol) {
        if (board[row][col] == Symbol.EMPTY) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }


}
