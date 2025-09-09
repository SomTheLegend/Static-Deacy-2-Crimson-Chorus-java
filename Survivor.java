package in.stl.staticdecay2;

/**
 * Represents a friendly NPC Survivor.
 * Survivors have a special skill and a morale level.
 */
public class Survivor extends Character {

    /**
     * The special skill this survivor possesses.
     */
    public final Skill skill;
    private int morale;

    /**
     * Constructs a new Survivor.
     *
     * @param name  The name of the survivor.
     * @param skill The survivor's special skill.
     * @param x     The initial X-coordinate.
     * @param y     The initial Y-coordinate.
     */
    public Survivor(String name, Skill skill, int x, int y) {
        super(name, 80, 10, x, y);
        this.skill = skill;
        this.morale = 75; // Survivors start with a decent morale.
    }

    /**
     * Gets the survivor's skill.
     *
     * @return The skill.
     */
    public Skill getSkill() {
        return skill;
    }

    /**
     * Gets the survivor's current morale level.
     *
     * @return The morale level (0-100).
     */
    public int getMorale() {
        return morale;
    }

    /**
     * Changes the survivor's morale by a given amount.
     * Morale is clamped between 0 and 100.
     *
     * @param amount The amount to change morale by (can be negative).
     */
    public void changeMorale(int amount) {
        morale = Math.max(0, Math.min(100, morale + amount));
    }
}
