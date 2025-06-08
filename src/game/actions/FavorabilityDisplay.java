package game.actions;

import edu.monash.fit2099.engine.items.Item;
import game.actors.FavorabilityNPC;

/**
 * A utility class for formatting and displaying favorability-related information.
 * This class provides methods to format favorability values and gift interaction results
 * in a consistent and user-friendly way.
 *
 * @author Wanyue Li
 * @see FavorabilityNPC
 * @see Favorability
 */
public class FavorabilityDisplay {
    /** Format string for displaying favorability value */
    private static final String FAVORABILITY_FORMAT = "Favorability: %d";

    /**
     * Formats the favorability display for an NPC.
     * Returns a string showing the NPC's current favorability value.
     *
     * @param npc the NPC whose favorability is to be displayed
     * @return a formatted string showing the NPC's favorability value
     */
    public String formatFavorabilityDisplay(FavorabilityNPC npc) {
        return String.format(FAVORABILITY_FORMAT, npc.getFavorability());
    }

    /**
     * Formats the result of a gift interaction.
     * Returns a string describing who gave what to whom and how the favorability changed.
     *
     * @param npc the NPC who received the gift
     * @param item the item that was given
     * @param change the amount by which favorability changed
     * @return a formatted string describing the gift interaction and its effect
     */
    public String formatGiftResult(FavorabilityNPC npc, Item item, int change) {
        String changeText = change > 0 ? "increased" : "decreased";
        return String.format("%s gave %s to %s. Favorability %s by %d.",
                npc.getLastActor(), item, npc, changeText, Math.abs(change));
    }
}