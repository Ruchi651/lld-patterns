package problems.tictactoe;

public class HumanPlayer implements Player {
    private String name;
    private Symbol symbol;

    public HumanPlayer(String name, Symbol symbol) {
        this.name = name;
        this.symbol = symbol;
    }

    @Override
    public Symbol getSymbol() {
        return symbol;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean makeMove(Board board, int row, int col) {
        if (board.placeSymbol(row, col, symbol)) {
            System.out.println(name + " placed " + symbol + " at position (" + row + ", " + col + ")");
            return true;
        }
        return false;
    }
    
}
