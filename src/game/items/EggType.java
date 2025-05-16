package game.items;
/**
 * {@code EggType} defines the possible types of eggs in the game.
 * <p>
 * Each egg type determines the creature that will hatch from the egg and its associated hatching conditions.
 * </p>
 * <ul>
 *     <li>{@link #GOLDEN_BEETLE}: Hatches into a {@code GoldenBeetle} when near cursed grounds and no actor is present.</li>
 *     <li>{@link #OMEN_SHEEP}: Hatches into an {@code OmenSheep} when near grace grounds, or after a certain number of turns if conditions are not met.</li>
 * </ul>
 * Created by:
 * @author Najah Zumana
 * Modified by:
 * @author Yang Derun
 */


public enum EggType {
    /**
     * Represents an egg that will hatch into a Golden Beetle.
     */
    GOLDEN_BEETLE,
    /**
     * Represents an egg that will hatch into an Omen Sheep.
     */
    OMEN_SHEEP
}
