import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BoardTest {
    @Test
    void defaultsToThreeByThreeAndStartsEmpty() {
        Board board = new Board();

        assertEquals(3, board.getSize());
        assertNull(board.getCell(0, 0));
        assertFalse(board.isFull());
    }

    @Test
    void placesMarksAndRejectsOccupiedOrOutOfBoundsCells() {
        Board board = new Board();
        board.place(1, 1, Symbol.X);

        assertEquals(Symbol.X, board.getCell(1, 1));
        assertThrows(InvalidMoveException.class, () -> board.place(1, 1, Symbol.O));
        assertThrows(InvalidMoveException.class, () -> board.place(-1, 0, Symbol.O));
        assertEquals(Symbol.X, board.getCell(1, 1));
    }

    @Test
    void detectsRowsColumnsAndBothDiagonals() {
        Board rowBoard = new Board();
        rowBoard.place(1, 0, Symbol.X);
        rowBoard.place(1, 1, Symbol.X);
        rowBoard.place(1, 2, Symbol.X);
        assertTrue(rowBoard.hasWinningLine(1, 2, Symbol.X));

        Board columnBoard = new Board();
        columnBoard.place(0, 2, Symbol.O);
        columnBoard.place(1, 2, Symbol.O);
        columnBoard.place(2, 2, Symbol.O);
        assertTrue(columnBoard.hasWinningLine(2, 2, Symbol.O));

        Board diagonalBoard = new Board();
        diagonalBoard.place(0, 0, Symbol.X);
        diagonalBoard.place(1, 1, Symbol.X);
        diagonalBoard.place(2, 2, Symbol.X);
        assertTrue(diagonalBoard.hasWinningLine(2, 2, Symbol.X));

        Board antiDiagonalBoard = new Board();
        antiDiagonalBoard.place(0, 2, Symbol.O);
        antiDiagonalBoard.place(1, 1, Symbol.O);
        antiDiagonalBoard.place(2, 0, Symbol.O);
        assertTrue(antiDiagonalBoard.hasWinningLine(2, 0, Symbol.O));
    }

    @Test
    void countersAreSeparateBySymbolAndBoardSize() {
        Board board = new Board(4);
        board.place(0, 0, Symbol.X);
        board.place(0, 1, Symbol.O);
        board.place(1, 0, Symbol.X);
        board.place(1, 1, Symbol.O);
        board.place(2, 0, Symbol.X);
        board.place(2, 1, Symbol.O);
        board.place(3, 0, Symbol.X);

        assertTrue(board.hasWinningLine(3, 0, Symbol.X));
        assertFalse(board.hasWinningLine(2, 1, Symbol.O));
    }
}
