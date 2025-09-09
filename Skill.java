package in.stl.staticdecay2;

/**
 * Represents special skills that a Survivor can possess.
 * Each skill provides a specific benefit.
 */
public enum Skill {

    MEDIC("Heals allies in the field."),
    SCAVENGER("Finds extra resources on runs."),
    ENGINEER("Builds and repairs fortifications faster."),
    FIGHTER("Provides a defensive bonus during raids."),
    FARMER("Improves food generation at the sanctuary.");

    private final String description;

    /**
     * Constructs a new Skill enum constant.
     *
     * @param description The description of the skill's effect.
     */
    Skill(String description) {
        this.description = description;
    }

    /**
     * Gets the description of the skill.
     *
     * @return A string explaining what the skill does.
     */
    public String getDescription() {
        return description;
    }
}
