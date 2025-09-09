package in.stl.staticdecay2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a single area or map in the game world.
 */
public class GameZone {

    private final String name;
    private final int width;
    private final int height;
    private final char[][] layout;
    private final List<Character> characters = new ArrayList<>();

    /**
     * Constructs a new GameZone.
     *
     * @param name   The name of the zone.
     * @param layout A 2D char array representing the map layout.
     */
    public GameZone(String name, char[][] layout) {
        this.name = name;
        this.layout = layout;
        this.height = layout.length;
        this.width = layout[0].length;
    }

    /**
     * Gets the name of the zone.
     * @return The zone's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the width of the zone.
     * @return The width in tiles.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the zone.
     * @return The height in tiles.
     */
    public int getHeight() {
        return height;
    }

    /**
     * Adds a character to the zone.
     *
     * @param c The character to add.
     */
    public void addCharacter(Character c) {
        characters.add(c);
    }

    /**
     * Removes a character from the zone.
     *
     * @param c The character to remove.
     */
    public void removeCharacter(Character c) {
        characters.remove(c);
    }

    /**
     * Gets the list of characters currently in the zone.
     * The returned list is unmodifiable.
     *
     * @return An unmodifiable list of characters.
     */
    public List<Character> getCharacters() {
        return Collections.unmodifiableList(characters);
    }

    /**
     * Gets the map tile at a specific coordinate.
     * Returns a wall tile ('#') if the coordinates are out of bounds.
     *
     * @param x The X-coordinate.
     * @param y The Y-coordinate.
     * @return The character representing the tile.
     */
    public char getTile(int x, int y) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            return layout[y][x];
        }
        return '#'; // Return a solid wall for out-of-bounds, a safe default.
    }
}
