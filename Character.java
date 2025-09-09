package in.stl.staticdecay2;

/**
 * An abstract base class for all characters in the game, including the player, NPCs, and creatures.
 */
public abstract class Character {

    private final int id = IDGenerator.nextID();
    private String name;
    private int hp;
    private int maxHp;
    private int attack;
    private int x;
    private int y;

    /**
     * Constructs a new Character.
     *
     * @param name   The name of the character.
     * @param hp     The character's initial and maximum health points.
     * @param attack The character's attack power.
     * @param x      The initial X-coordinate of the character.
     * @param y      The initial Y-coordinate of the character.
     */
    public Character(String name, int hp, int attack, int x, int y) {
        this.name = name;
        this.hp = hp;
        this.maxHp = hp;
        this.attack = attack;
        this.x = x;
        this.y = y;
    }

    /**
     * Gets the unique ID of the character.
     * @return the character's ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the name of the character.
     * @return the character's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the current health points of the character.
     * @return current HP.
     */
    public int getHp() {
        return hp;
    }

    /**
     * Gets the maximum health points of the character.
     * @return maximum HP.
     */
    public int getMaxHp() {
        return maxHp;
    }

    /**
     * Gets the attack power of the character.
     * @return attack power.
     */
    public int getAttack() {
        return attack;
    }

    /**
     * Gets the X-coordinate of the character.
     * @return X-coordinate.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y-coordinate of the character.
     * @return Y-coordinate.
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the X-coordinate of the character.
     * @param x the new X-coordinate.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Sets the Y-coordinate of the character.
     * @param y the new Y-coordinate.
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Checks if the character is still alive.
     *
     * @return true if HP is greater than 0, false otherwise.
     */
    public boolean isAlive() {
        return hp > 0;
    }

    /**
     * Reduces the character's health by a specified amount.
     * HP will not drop below 0.
     *
     * @param damage The amount of damage to take.
     */
    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }
}
