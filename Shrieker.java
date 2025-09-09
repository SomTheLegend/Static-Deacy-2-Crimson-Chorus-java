package in.stl.staticdecay2;

/**
 * Represents a Shrieker, a specific type of creature.
 */
public class Shrieker extends Creature {

    /**
     * Constructs a new Shrieker at a specific location.
     * Shriekers have predefined stats (50 HP, 15 Attack).
     *
     * @param x The initial X-coordinate.
     * @param y The initial Y-coordinate.
     */
    public Shrieker(int x, int y) {
        super("Shrieker", 50, 15, x, y);
    }
}
