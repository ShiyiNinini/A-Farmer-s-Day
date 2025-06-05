package game.plants;

import edu.monash.fit2099.engine.items.Item;
import game.items.Apple;
import game.items.Pear;
import game.items.Seed;

/**
 * A pear tree that can be watered and harvested.
 * Requires 3 waterings to bear fruit.
 * Harvesting costs 50 stamina.
 * 
 * @author Shiyi Ni
 */
public class PearTree extends FruitTree {

    /**
     * Constructor.
     */
    public PearTree() {
        super('p', "Pear Tree");
    }

    /**
     * Creates a seed that can be planted to grow a Pear Tree.
     *
     * @return A new {@link Seed} that will grow into an Pear Tree when planted
     */
    public static Seed createPearSeed() {
        return new Seed("Pear Seed", '*', new PearTree(), 35, 0);
    }

    /**
     * Returns the number of waterings required for this pear tree to bear fruit.
     * Apple trees are relatively quick to mature, requiring 3 waterings
     * before they will produce fruit.
     *
     * @return 3 - the number of water applications needed
     */
    @Override
    public int getRequiredWaterCount() {
        return 3;
    }

    /**
     * Returns the stamina cost for harvesting fruit from this pear tree.
     * Harvesting pears requires moderate physical effort, costing 50 stamina points.
     * This cost is applied regardless of whether the tree has fruit or is being
     * chopped down without fruit.
     *
     * @return 50 - the stamina cost for harvest/chop actions
     */
    @Override
    public int getHarvestStaminaCost() {
        return 50;
    }

    /**
     * Creates a new Pear item when this tree is harvested.
     * This method is called during the crop action when the tree has fruit.
     * Each harvest produces exactly one {@link Pear} item that will be
     * added to the harvesting actor's inventory.
     *
     * @return A new {@link Pear} item representing the fruit of this tree
     */
    @Override
    public Item createFruit() {
        return new Pear();
    }
} 