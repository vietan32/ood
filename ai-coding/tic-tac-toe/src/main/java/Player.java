import java.util.Objects;

/** An immutable player identity and mark. */
public final class Player {
    private final String name;
    private final Symbol symbol;

    public Player(String name, Symbol symbol) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name must not be blank.");
        }
        this.name = name;
        this.symbol = Objects.requireNonNull(symbol, "symbol must not be null");
    }

    public String getName() {
        return name;
    }

    public Symbol getSymbol() {
        return symbol;
    }
}
