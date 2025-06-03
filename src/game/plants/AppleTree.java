package game.plants;

import edu.monash.fit2099.engine.items.Item;
import game.items.Apple;
import game.items.Seed;

/**
 * An apple tree that can be watered and harvested.
 * Requires 2 waterings to bear fruit.
 * Harvesting costs 30 stamina.
 * 
 * @author Shiyi Ni
 */
public class AppleTree extends FruitTree {
    /**
     * Constructor.
     */
    public AppleTree() {
        super('a', "Apple Tree");
    }

    /**
     * Creates a seed that can be planted to grow an Apple Tree.
     *
     * @return A new {@link Seed} that will grow into an Apple Tree when planted
     */
    public static Seed createAppleSeed() {
        return new Seed("Apple Seed", '*', new AppleTree(), 15, 0);
    }

    /**
     * Returns the number of waterings required for this apple tree to bear fruit.
     * Apple trees are relatively quick to mature, requiring only 2 waterings
     * before they will produce fruit.
     *
     * @return 2 - the number of water applications needed
     */
    @Override
    public int getRequiredWaterCount() {
        return 2;
    }

    /**
     * Returns the stamina cost for harvesting fruit from this apple tree.
     * Harvesting apples requires moderate physical effort, costing 30 stamina points.
     * This cost is applied regardless of whether the tree has fruit or is being
     * chopped down without fruit.
     *
     * @return 30 - the stamina cost for harvest/chop actions
     */
    @Override
    public int getHarvestStaminaCost() {
        return 30;
    }

    /**
     * Creates a new Apple item when this tree is harvested.
     * This method is called during the crop action when the tree has fruit.
     * Each harvest produces exactly one {@link Apple} item that will be
     * added to the harvesting actor's inventory.
     *
     * @return A new {@link Apple} item representing the fruit of this tree
     */
    @Override
    public Item createFruit() {
        return new Apple();
    }
}