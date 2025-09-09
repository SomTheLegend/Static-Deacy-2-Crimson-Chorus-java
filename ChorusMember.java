package in.stl.staticdecay2;

/**
 * Represents a Chorus Member, a type of enemy character in the game.
 */
public class ChorusMember extends Character {

    /**
     * Constructs a new ChorusMember.
     *
     * @param name   The name of the Chorus Member.
     * @param hp     The health points.
     * @param attack The attack power.
     * @param x      The initial X-coordinate.
     * @param y      The initial Y-coordinate.
     */
    public ChorusMember(String name, int hp, int attack, int x, int y) {
        super(name, hp, attack, x, y);
    }
}
