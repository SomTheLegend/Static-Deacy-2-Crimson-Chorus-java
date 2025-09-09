package in.stl.staticdecay2;

/**
 * Represents a generic creature, a type of enemy character in the game.
 */
public class Creature extends Character {

    /**
     * Constructs a new Creature.
     *
     * @param name   The name of the creature.
     * @param hp     The health points.
     * @param attack The attack power.
     * @param x      The initial X-coordinate.
     * @param y      The initial Y-coordinate.
     */
    public Creature(String name, int hp, int attack, int x, int y) {
        super(name, hp, attack, x, y);
    }
}
