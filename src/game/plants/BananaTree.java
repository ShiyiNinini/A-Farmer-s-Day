package game.plants;

import edu.monash.fit2099.engine.items.Item;
import game.items.Apple;
import game.items.Banana;
import game.items.Seed;

/**
 * A banana tree that can be watered and harvested.
 * Requires 4 waterings to bear fruit.
 * Harvesting costs 75 stamina.
 * 
 * @author Shiyi Ni
 */
public class BananaTree extends FruitTree {

    /**
     * Constructs a new Banana Tree.
     * Creates a banana tree with display character 'n' and the name "Banana Tree".
     * The tree starts without fruit and requires 4 waterings to become productive,
     * making it the most demanding fruit tree in terms of cultivation time.
     */
    public BananaTree() {
        super('n', "Banana Tree");
    }

    /**
     * Creates a seed that can be planted to grow a Banana Tree.
     * This method creates a Banana Seed
     *
     * @return A new {@link Seed} that will grow into a Banana Tree when planted
     */
    public static Seed createBananaSeed() {
        return new Seed("Banana Seed", '*', new BananaTree(), 30, 0);
    }

    /**
     * Returns the number of waterings required for this banana tree to bear fruit.
     * Banana trees require the most patience among all fruit trees, needing 4 waterings
     * before they will produce fruit. This makes them a long-term investment that
     * requires consistent care and water resource management.
     *
     * @return 4 - the number of water applications needed (highest among fruit trees)
     */
    @Override
    public int getRequiredWaterCount() {
        return 4;
    }

    /**
     * Returns the stamina cost for harvesting fruit from this banana tree.
     * Harvesting bananas is the most physically demanding tree operation, requiring
     * 75 stamina points.
     *
     * @return 75 - the stamina cost for harvest/chop actions
     */
    @Override
    public int getHarvestStaminaCost() {
        return 75;
    }

    /**
     * Creates a new Banana item when this tree is harvested.
     * This method is called during the crop action when the tree has fruit.
     * Each harvest produces exactly one {@link Banana} item that will be
     * added to the harvesting actor's inventory.
     *
     * @return A new {@link Banana} item representing the fruit of this tree
     */
    @Override
    public Item createFruit() {
        return new Banana();
    }
} 