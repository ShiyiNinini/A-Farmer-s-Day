package game.plants;

import edu.monash.fit2099.engine.items.Item;
import game.items.Pear;
import game.items.Seed;

/**
 * A pear tree that can be watered and harvested.
 * Requires 3 waterings to bear fruit.
 * Harvesting costs 50 stamina.
 * 
 * @author Assistant
 */
public class PearTree extends FruitTree {

    public PearTree() {
        super('p', "Pear Tree");
    }

    public static Seed createPearSeed() {
        return new Seed("Pear Seed", '*', new PearTree(), 35, 0);
    }

    @Override
    public int getRequiredWaterCount() {
        return 3;
    }

    @Override
    public int getHarvestStaminaCost() {
        return 50;
    }

    @Override
    public Item createFruit() {
        return new Pear();
    }
} 