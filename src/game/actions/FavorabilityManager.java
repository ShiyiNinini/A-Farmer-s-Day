package game.actions;

import edu.monash.fit2099.engine.items.Item;
import game.items.OmenSheepEgg;
import game.items.GoldenEgg;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;
import game.weapons.Katana;

import java.util.HashMap;
import java.util.Map;

/**
 * A class that manages favorability changes for different items.
 * This class maintains a mapping of items to their favorability change values
 * and provides methods to calculate favorability changes.
 */
public class FavorabilityManager {
    private static final Map<Class<? extends Item>, Integer> FAVORABILITY_CHANGES;
    private static final int OMEN_SHEEP_EGG_CHANGE = 20;
    private static final int BROADSWORD_CHANGE = 50;
    private static final int DRAGONSLAYER_CHANGE = 50;
    private static final int GOLDEN_EGG_CHANGE = -30;
    private static final int KATANA_CHANGE = -10;

    static {
        FAVORABILITY_CHANGES = new HashMap<>();
        FAVORABILITY_CHANGES.put(OmenSheepEgg.class, OMEN_SHEEP_EGG_CHANGE);
        FAVORABILITY_CHANGES.put(Broadsword.class, BROADSWORD_CHANGE);
        FAVORABILITY_CHANGES.put(DragonslayerGreatsword.class, DRAGONSLAYER_CHANGE);
        FAVORABILITY_CHANGES.put(GoldenEgg.class, GOLDEN_EGG_CHANGE);
        FAVORABILITY_CHANGES.put(Katana.class, KATANA_CHANGE);
    }

    public int calculateFavorabilityChange(Item item) {
        return FAVORABILITY_CHANGES.getOrDefault(item.getClass(), 0);
    }
} 