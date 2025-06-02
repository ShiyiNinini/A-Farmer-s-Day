package game.Plants;

import edu.monash.fit2099.engine.items.Item;
import game.items.Apple;
import game.items.Seed;

/**
 * An apple tree that can be watered and harvested.
 * Requires 2 waterings to bear fruit.
 * Harvesting costs 30 stamina.
 * 
 * @author Assistant
 */
public class AppleTree extends FruitTree {
    /**
     * Constructor.
     */
    public AppleTree() {
        super('a', "Apple Tree");
    }

    public static Seed createAppleSeed() {
        return new Seed("Apple Seed", '*', new AppleTree(), 15, 0);
    }

    @Override
    public int getRequiredWaterCount() {
        return 2;
    }

    @Override
    public int getHarvestStaminaCost() {
        return 30;
    }

    @Override
    public Item createFruit() {
        return new Apple();
    }
}