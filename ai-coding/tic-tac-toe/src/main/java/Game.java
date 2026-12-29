import java.util.Objects;

/** Coordinates turns and game state without performing console I/O. */
public final class Game {
    private final Board board;
    private final Player[] players;
    private int currentPlayerIndex;
    private GameStatus status = GameStatus.IN_PROGRESS;
    private Player winner;

    public Game(Player firstPlayer, Player secondPlayer) {
        this(3, firstPlayer, secondPlayer);
    }

    public Game(int boardSize, Player firstPlayer, Player secondPlayer) {
        Objects.requireNonNull(firstPlayer, "firstPlayer must not be null");
        Objects.requireNonNull(secondPlayer, "secondPlayer must not be null");
        if (firstPlayer.getSymbol() == secondPlayer.getSymbol()) {
            throw new IllegalArgumentException("Players must use distinct symbols.");
        }
        this.board = new Board(boardSize);
        this.players = new Player[]{firstPlayer, secondPlayer};
    }

    public Board getBoard() {
        return board;
    }

    public GameStatus getStatus() {
        return status;
    }

    /** Returns the player whose turn it is, or null after the game ends. */
    public Player getCurrentPlayer() {
        return status == GameStatus.IN_PROGRESS ? players[currentPlayerIndex] : null;
    }

    public Player getWinner() {
        return winner;
    }

    /** Applies the current player's move and returns the resulting game status. */
    public GameStatus makeMove(int row, int column) {
        if (status != GameStatus.IN_PROGRESS) {
            throw new InvalidMoveException("The game is already over.");
        }

        Player player = players[currentPlayerIndex];
        board.place(row, column, player.getSymbol());
        if (board.hasWinningLine(row, column, player.getSymbol())) {
            winner = player;
            status = GameStatus.WIN;
        } else if (board.isFull()) {
            status = GameStatus.DRAW;
        } else {
            currentPlayerIndex = 1 - currentPlayerIndex;
        }
        return status;
    }
}
