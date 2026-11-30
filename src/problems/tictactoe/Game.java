package problems.tictactoe;

public class Game {
    Board board;
    Player player1;
    Player player2;
    WinningStrategy[] winningStrategy;
    
    public Game(int rows, int cols) {
        board = Board.getInstance(rows, cols);
        player1 = new HumanPlayer("Player 1", Symbol.X);
        player2 = new HumanPlayer("Player 2", Symbol.O);
        winningStrategy = new WinningStrategy[] {
            new RowWinningStrategy(),
            new ColumnWinningStrategy(),
            new DiagonalWinningStrategy()
        };
    }

    void play() {
        int turn = 0;
        while (true) {
            Player currentPlayer = (turn % 2 == 0) ? player1 : player2;
            // Here you would get the row and col from user input, for simplicity we will just use random values
            int row = (int) (Math.random() * board.getBoard().length);
            int col = (int) (Math.random() * board.getBoard()[0].length);
            if (currentPlayer.makeMove(board, row, col)) {
                turn++;
                printBoard();
                if (checkWin(currentPlayer.getSymbol(), row, col)) {
                    System.out.println(currentPlayer.getName() + " wins!");
                    break;
                }
                if (turn == board.getBoard().length * board.getBoard()[0].length) {
                    System.out.println("It's a draw!");
                    break;
                }
            }
        }
    }

    void printBoard() {
        Symbol[][] currentBoard = board.getBoard();
        for (int i = 0; i < currentBoard.length; i++) {
            for (int j = 0; j < currentBoard[i].length; j++) {
                System.out.print(currentBoard[i][j] + " ");
            }
            System.out.println();
        }
    }

    boolean checkWin(Symbol symbol, int row, int col) {
        for (WinningStrategy strategy : winningStrategy) {
            if (strategy.isWinning(board, symbol, row, col)) {
                return true;
            }
        }
        return false;
    }


}
