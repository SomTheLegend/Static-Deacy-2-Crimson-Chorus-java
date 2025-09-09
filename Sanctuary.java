package in.stl.staticdecay2;

import java.util.*;

/**
 * Represents the player's home base, managing resources, survivors, and defenses.
 */
public class Sanctuary {

    private int food = 50;
    private int water = 50;
    private int materials = 20;
    private final List<Survivor> community = new ArrayList<>();
    private final Map<String, BaseDefense> defenses = new HashMap<>();

    /**
     * Constructs the Sanctuary and initializes its starting defenses.
     */
    public Sanctuary() {
        defenses.put("Barricades", new BaseDefense("Barricades", 5, Map.of("Materials", 20)));
        defenses.put("Workshop", new BaseDefense("Workshop", 1, Map.of("Materials", 50)));
        defenses.put("Rooftop Garden", new BaseDefense("Rooftop Garden", 3, Map.of("Materials", 30)));
    }

    // --- Resource Management ---

    public int getFood() {
        return food;
    }

    public int getWater() {
        return water;
    }

    public int getMaterials() {
        return materials;
    }

    public void addMaterials(int amount) {
        if (amount > 0) {
            this.materials += amount;
        }
    }

    /**
     * Attempts to use a specified amount of materials.
     *
     * @param amount The amount of materials to use.
     * @return true if the materials were available and used, false otherwise.
     */
    public boolean useMaterials(int amount) {
        if (materials >= amount) {
            materials -= amount;
            return true;
        }
        return false;
    }

    // --- Community Management ---

    /**
     * Adds a survivor to the sanctuary's community.
     *
     * @param s The survivor to add.
     */
    public void addSurvivor(Survivor s) {
        community.add(s);
    }

    /**
     * Checks if a survivor is part of the community.
     *
     * @param s The survivor to check.
     * @return true if the survivor is in the community, false otherwise.
     */
    public boolean isMember(Survivor s) {
        return community.stream().anyMatch(member -> member.getId() == s.getId());
    }

    /**
     * Gets a read-only list of the survivors in the community.
     *
     * @return An unmodifiable list of survivors.
     */
    public List<Survivor> getCommunity() {
        return Collections.unmodifiableList(community);
    }

    // --- Defense Management ---

    /**
     * Gets a read-only map of the base's defenses.
     *
     * @return An unmodifiable map of defenses.
     */
    public Map<String, BaseDefense> getDefenses() {
        return Collections.unmodifiableMap(defenses);
    }

    /**
     * Calculates the total defense rating of the sanctuary.
     * The rating is based on barricade level and the skills of the survivors.
     *
     * @return The total defense rating.
     */
    public int getDefenseRating() {
        int rating = 0;
        BaseDefense barricades = defenses.get("Barricades");
        if (barricades != null) {
            rating += barricades.getLevel() * 10;
        }
        rating += (int) (community.stream().filter(s -> s.getSkill() == Skill.FIGHTER).count() * 10);
        return rating;
    }

    // --- Game State & Updates ---

    /**
     * Provides a formatted string of the sanctuary's current resource and population status.
     *
     * @return A status string.
     */
    public String getStatus() {
        return String.format("Food: %d | Water: %d | Materials: %d | Survivors: %d",
                food, water, materials, community.size() + 1); // +1 for the player
    }

    /**
     * Processes the daily consumption and production of resources.
     *
     * @return A string summarizing the daily changes.
     */
    public String dailyUpdate() {
        int consumption = community.size() + 1; // Survivors + player
        int foodGenerated = 0;
        BaseDefense garden = defenses.get("Rooftop Garden");
        if (garden != null) {
            foodGenerated = garden.getLevel() * 2; // Each level produces 2 food
        }

        food = Math.max(0, food + foodGenerated - consumption);
        water = Math.max(0, water - consumption);

        if (food == 0 || water == 0) {
            // Apply morale penalty or other effects here in the future
            return "Daily Report: Rations are low! Morale has dropped.";
        }

        return String.format("Daily Report: Consumed %d food/water. Generated %d food.",
                consumption, foodGenerated);
    }
}
