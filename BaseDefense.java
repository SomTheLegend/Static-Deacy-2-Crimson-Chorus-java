package in.stl.staticdecay2;

import java.util.Map;

/**
 * Represents a defensive structure in the base.
 */
public class BaseDefense {

    private final String name;
    private int level;
    private final int maxLevel;
    private final Map<String, Integer> baseMaterialCost;

    /**
     * Constructs a new BaseDefense.
     *
     * @param name             The name of the defense.
     * @param maxLevel         The maximum level this defense can reach.
     * @param baseMaterialCost A map of material names to the base cost for upgrading.
     */
    public BaseDefense(String name, int maxLevel, Map<String, Integer> baseMaterialCost) {
        this.name = name;
        this.maxLevel = maxLevel;
        this.baseMaterialCost = baseMaterialCost;
        this.level = 0;
    }

    /**
     * Gets the name of the defense.
     *
     * @return The name of the defense.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the current level of the defense.
     *
     * @return The current level.
     */
    public int getLevel() {
        return level;
    }

    /**
     * Gets the maximum level of the defense.
     *
     * @return The maximum level.
     */
    public int getMaxLevel() {
        return maxLevel;
    }

    /**
     * Gets the base material cost for upgrading.
     *
     * @return The map of base material costs.
     */
    public Map<String, Integer> getBaseMaterialCost() {
        return baseMaterialCost;
    }

    /**
     * Calculates the cost to upgrade to the next level.
     *
     * @return The cost in materials to upgrade, or -1 if the cost cannot be calculated.
     */
    public int getUpgradeCost() {
        int baseCost = baseMaterialCost.getOrDefault("Materials", 0);
        if (baseCost == 0) {
            // Or throw an exception, depending on desired error handling
            return -1;
        }
        return baseCost * (level + 1);
    }

    /**
     * Checks if the defense can be upgraded further.
     *
     * @return true if the defense is not yet at its maximum level, false otherwise.
     */
    public boolean canUpgrade() {
        return level < maxLevel;
    }

    /**
     * Increases the level of the defense by one.
     */
    public void upgrade() {
        if (canUpgrade()) {
            level++;
        }
    }
}
