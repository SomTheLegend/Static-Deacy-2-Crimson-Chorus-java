package in.stl.staticdecay2;

/**
 * Represents the symbols used to display different character types on the game map.
 */
public enum CharacterSymbol {

    PLAYER('@'),
    SURVIVOR('S'),
    CHORUS_MEMBER('C'),
    CREATURE('M'),
    UNKNOWN('?');

    private final char symbol;

    /**
     * Constructs a new CharacterSymbol.
     *
     * @param symbol The character to be used for display.
     */
    CharacterSymbol(final char symbol) {
        this.symbol = symbol;
    }

    /**
     * Gets the display symbol for the character type.
     *
     * @return The character symbol.
     */
    public char getSymbol() {
        return symbol;
    }

}
