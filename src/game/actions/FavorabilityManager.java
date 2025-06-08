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
 * and provides methods to calculate favorability changes based on item types.
 * The favorability system allows NPCs to track their relationship with other actors
 * through a numerical value that can be modified by various item interactions.
 *
 * @author Wanyue Li
 * @see Favorability
 * @see FavorabilityDisplay
 */
public class FavorabilityManager {
    /** Mapping of item classes to their favorability change values */
    private static final Map<Class<? extends Item>, Integer> FAVORABILITY_CHANGES;

    /** Favorability change value for OmenSheepEgg */
    private static final int OMEN_SHEEP_EGG_CHANGE = 20;

    /** Favorability change value for Broadsword */
    private static final int BROADSWORD_CHANGE = 50;

    /** Favorability change value for DragonslayerGreatsword */
    private static final int DRAGONSLAYER_CHANGE = 50;

    /** Favorability change value for GoldenEgg (negative) */
    private static final int GOLDEN_EGG_CHANGE = -30;

    /** Favorability change value for Katana (negative) */
    private static final int KATANA_CHANGE = -10;

    static {
        FAVORABILITY_CHANGES = new HashMap<>();
        FAVORABILITY_CHANGES.put(OmenSheepEgg.class, OMEN_SHEEP_EGG_CHANGE);
        FAVORABILITY_CHANGES.put(Broadsword.class, BROADSWORD_CHANGE);
        FAVORABILITY_CHANGES.put(DragonslayerGreatsword.class, DRAGONSLAYER_CHANGE);
        FAVORABILITY_CHANGES.put(GoldenEgg.class, GOLDEN_EGG_CHANGE);
        FAVORABILITY_CHANGES.put(Katana.class, KATANA_CHANGE);
    }

    /**
     * Calculates the favorability change for a given item.
     * Returns the favorability change value associated with the item's class,
     * or 0 if the item type is not registered in the favorability system.
     *
     * @param item the item for which to calculate the favorability change
     * @return the favorability change value for the given item
     */
    public int calculateFavorabilityChange(Item item) {
        return FAVORABILITY_CHANGES.getOrDefault(item.getClass(), 0);
    }
}