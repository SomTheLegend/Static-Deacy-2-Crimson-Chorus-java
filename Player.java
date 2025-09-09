package in.stl.staticdecay2;

/**
 * Represents the player character in the game.
 */
public class Player extends Character {

    /**
     * Constructs a new Player character at a specific location.
     * The player has predefined stats (100 HP, 15 Attack).
     *
     * @param x The initial X-coordinate.
     * @param y The initial Y-coordinate.
     */
    public Player(int x, int y) {
        super("You", 100, 15, x, y);
    }
}
