package in.stl.staticdecay2;

/**
 * Represents a Night Stalker, a specific type of creature that is likely more dangerous at night.
 */
public class NightStalker extends Creature {

    /**
     * Constructs a new Night Stalker at a specific location.
     * Night Stalkers have predefined stats (70 HP, 20 Attack).
     *
     * @param x The initial X-coordinate.
     * @param y The initial Y-coordinate.
     */
    public NightStalker(int x, int y) {
        super("Night Stalker", 70, 20, x, y);
    }
}
