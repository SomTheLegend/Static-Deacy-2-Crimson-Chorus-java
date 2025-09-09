package in.stl.staticdecay2;

/**
 * Represents an item in the game.
 * This is a base class for different types of items like resources, weapons, or consumables.
 */
public class Item {

    private final String name;
    private final String description;

    /**
     * Constructs a new Item.
     *
     * @param name        The name of the item.
     * @param description A brief description of the item.
     */
    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Gets the name of the item.
     *
     * @return The item's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the description of the item.
     *
     * @return The item's description.
     */
    public String getDescription() {
        return description;
    }
}
