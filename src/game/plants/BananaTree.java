package game.plants;

import edu.monash.fit2099.engine.items.Item;
import game.items.Banana;
import game.items.Seed;

/**
 * A banana tree that can be watered and harvested.
 * Requires 4 waterings to bear fruit.
 * Harvesting costs 75 stamina.
 * 
 * @author Assistant
 */
public class BananaTree extends FruitTree {

    public BananaTree() {
        super('n', "Banana Tree");
    }

    public static Seed createBananaSeed() {
        return new Seed("Banana Seed", '*', new BananaTree(), 30, 0);
    }

    @Override
    public int getRequiredWaterCount() {
        return 4;
    }

    @Override
    public int getHarvestStaminaCost() {
        return 75;
    }

    @Override
    public Item createFruit() {
        return new Banana();
    }
} 