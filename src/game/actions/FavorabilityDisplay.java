package game.actions;

import edu.monash.fit2099.engine.items.Item;
import game.actors.FavorabilityNPC;

public class FavorabilityDisplay {
    private static final String FAVORABILITY_FORMAT = "Favorability: %d";

    public String formatFavorabilityDisplay(FavorabilityNPC npc) {
        return String.format(FAVORABILITY_FORMAT, npc.getFavorability());
    }

    public String formatGiftResult(FavorabilityNPC npc, Item item, int change) {
        String changeText = change > 0 ? "increased" : "decreased";
        return String.format("%s gave %s to %s. Favorability %s by %d.",
                npc.getLastActor(), item, npc, changeText, Math.abs(change));
    }
} 