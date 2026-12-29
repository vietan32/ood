/** Thrown when a move cannot be applied to the current game or board. */
public class InvalidMoveException extends RuntimeException {
    public InvalidMoveException(String message) {
        super(message);
    }
}
