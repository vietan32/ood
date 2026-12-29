import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class GameTest {
    private final Player xPlayer = new Player("Alice", Symbol.X);
    private final Player oPlayer = new Player("Bob", Symbol.O);

    @Test
    void alternatesPlayersAfterValidMoves() {
        Game game = new Game(xPlayer, oPlayer);

        assertSame(xPlayer, game.getCurrentPlayer());
        game.makeMove(0, 0);
        assertSame(oPlayer, game.getCurrentPlayer());
        game.makeMove(1, 0);
        assertSame(xPlayer, game.getCurrentPlayer());
    }

    @Test
    void invalidMovesDoNotChangeTurnOrBoard() {
        Game game = new Game(xPlayer, oPlayer);
        game.makeMove(0, 0);

        assertThrows(InvalidMoveException.class, () -> game.makeMove(0, 0));
        assertThrows(InvalidMoveException.class, () -> game.makeMove(3, 0));
        assertSame(oPlayer, game.getCurrentPlayer());
        assertEquals(GameStatus.IN_PROGRESS, game.getStatus());
    }

    @Test
    void detectsRowWinAndRejectsMovesAfterGameEnds() {
        Game game = new Game(xPlayer, oPlayer);
        game.makeMove(0, 0); // X
        game.makeMove(1, 0); // O
        game.makeMove(0, 1); // X
        game.makeMove(1, 1); // O

        assertEquals(GameStatus.WIN, game.makeMove(0, 2));
        assertSame(xPlayer, game.getWinner());
        assertNull(game.getCurrentPlayer());
        assertThrows(InvalidMoveException.class, () -> game.makeMove(2, 2));
    }

    @Test
    void detectsColumnWin() {
        Game game = new Game(xPlayer, oPlayer);
        game.makeMove(0, 0); // X
        game.makeMove(0, 1); // O
        game.makeMove(1, 0); // X
        game.makeMove(1, 1); // O

        assertEquals(GameStatus.WIN, game.makeMove(2, 0));
        assertSame(xPlayer, game.getWinner());
    }

    @Test
    void detectsDiagonalWin() {
        Game game = new Game(xPlayer, oPlayer);
        game.makeMove(0, 0); // X
        game.makeMove(0, 1); // O
        game.makeMove(1, 1); // X
        game.makeMove(0, 2); // O

        assertEquals(GameStatus.WIN, game.makeMove(2, 2));
        assertSame(xPlayer, game.getWinner());
    }

    @Test
    void detectsAntidiagonalWin() {
        Game game = new Game(xPlayer, oPlayer);
        game.makeMove(0, 2); // X
        game.makeMove(0, 0); // O
        game.makeMove(1, 1); // X
        game.makeMove(0, 1); // O

        assertEquals(GameStatus.WIN, game.makeMove(2, 0));
        assertSame(xPlayer, game.getWinner());
    }

    @Test
    void detectsDrawWhenBoardFillsWithoutWinner() {
        Game game = new Game(xPlayer, oPlayer);
        int[][] moves = {
                {0, 0}, {0, 1}, {0, 2},
                {1, 1}, {1, 0}, {1, 2},
                {2, 1}, {2, 0}, {2, 2}
        };
        GameStatus status = GameStatus.IN_PROGRESS;
        for (int[] move : moves) {
            status = game.makeMove(move[0], move[1]);
        }

        assertEquals(GameStatus.DRAW, status);
        assertNull(game.getWinner());
        assertNull(game.getCurrentPlayer());
        assertThrows(InvalidMoveException.class, () -> game.makeMove(0, 0));
    }

    @Test
    void requiresDistinctPlayerSymbols() {
        Player anotherX = new Player("Charlie", Symbol.X);
        assertThrows(IllegalArgumentException.class, () -> new Game(xPlayer, anotherX));
    }
}
