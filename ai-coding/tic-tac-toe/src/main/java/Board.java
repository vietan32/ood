import java.util.Objects;

/** An N-by-N board with O(1) win checks after each placement. */
public final class Board {
    private final int size;
    private final Symbol[][] cells;
    // Index 0 tracks X; index 1 tracks O.
    private final int[][] rowCounts;
    private final int[][] columnCounts;
    private final int[] mainDiagonalCounts = new int[2];
    private final int[] antiDiagonalCounts = new int[2];
    private int moves;

    /** Creates the default 3-by-3 board. */
    public Board() {
        this(3);
    }

    public Board(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("Board size must be at least 1.");
        }
        this.size = size;
        this.cells = new Symbol[size][size];
        this.rowCounts = new int[size][2];
        this.columnCounts = new int[size][2];
    }

    public int getSize() {
        return size;
    }

    /** Returns the cell's symbol, or null when the cell is empty. */
    public Symbol getCell(int row, int column) {
        checkBounds(row, column);
        return cells[row][column];
    }

    /** Places a symbol, or throws if the coordinate is invalid or occupied. */
    public void place(int row, int column, Symbol symbol) {
        checkBounds(row, column);
        if (symbol == null) {
            throw new InvalidMoveException("Symbol must not be null.");
        }
        if (cells[row][column] != null) {
            throw new InvalidMoveException("Cell is already occupied.");
        }

        cells[row][column] = symbol;
        int index = symbolIndex(symbol);
        rowCounts[row][index]++;
        columnCounts[column][index]++;
        if (row == column) {
            mainDiagonalCounts[index]++;
        }
        if (row + column == size - 1) {
            antiDiagonalCounts[index]++;
        }
        moves++;
    }

    /** Checks whether the symbol just placed at this coordinate completed a line. */
    public boolean hasWinningLine(int row, int column, Symbol symbol) {
        checkBounds(row, column);
        Objects.requireNonNull(symbol, "symbol must not be null");
        if (cells[row][column] != symbol) {
            return false;
        }
        int index = symbolIndex(symbol);
        return rowCounts[row][index] == size
                || columnCounts[column][index] == size
                || (row == column && mainDiagonalCounts[index] == size)
                || (row + column == size - 1 && antiDiagonalCounts[index] == size);
    }

    public boolean isFull() {
        return moves == size * size;
    }

    private void checkBounds(int row, int column) {
        if (row < 0 || row >= size || column < 0 || column >= size) {
            throw new InvalidMoveException("Move is outside the board.");
        }
    }

    private static int symbolIndex(Symbol symbol) {
        return symbol == Symbol.X ? 0 : 1;
    }
}
