package game.actions;

/**
 * Interface representing an actor's favorability system.
 * This interface provides methods to manage and check favorability levels.
 * Favorability is a numerical value that represents the relationship between
 * an NPC and other actors in the game. The value can range from -100 to 100,
 * where higher values indicate better relationships.
 *
 * @author Wanyue Li
 * @see FavorabilityManager
 * @see FavorabilityDisplay
 */
public interface Favorability {

    /**
     * Gets the current favorability value.
     * The value represents the current relationship level between this actor and others.
     *
     * @return the current favorability value
     */
    int getFavorability();

    /**
     * Modifies the favorability value by the given amount.
     * The new value will be clamped between -100 and 100.
     * Positive amounts increase favorability, negative amounts decrease it.
     *
     * @param amount the amount to modify the favorability by (can be positive or negative)
     */
    void modifyFavorability(int amount);

    /**
     * Checks if the favorability has reached its maximum value (100).
     * This can be used to determine if the relationship has reached its best possible state.
     *
     * @return true if favorability is at or above 100
     */
    boolean isMaxFavorability();

    /**
     * Checks if the favorability has reached its minimum value (-100).
     * This can be used to determine if the relationship has reached its worst possible state.
     *
     * @return true if favorability is at or below -100
     */
    boolean isMinFavorability();
}