package game.Plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Plants.FarmingManager;

/**
 * Abstract base class for all fruit-bearing trees.
 * This serves as the abstraction that the high-level FarmingManager depends on.
 * All operations are delegated to FarmingManager for centralized management.
 *
 * @author Assistant
 */
public abstract class FruitTree extends Ground {

    /**
     * Constructor for FruitTree.
     *
     * @param displayChar The character to display for this tree
     * @param name The name of this tree
     */
    public FruitTree(char displayChar, String name) {
        super(displayChar, name);
    }

    /**
     * Trees cannot be entered by actors.
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }

    // Abstract methods that concrete tree classes must implement
    public abstract int getRequiredWaterCount();
    public abstract int getHarvestStaminaCost();
    public abstract Item createFruit();

    // Core operations delegated to FarmingManager
    public String water(Actor actor, GameMap map) {
        return FarmingManager.waterTree(actor, this, map);
    }

    public String harvest(Actor actor, GameMap map) {
        return FarmingManager.harvestTree(actor,this, map);
    }

    public int getWaterCount() {
        return FarmingManager.getTreeWaterCount(this);
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        return FarmingManager.getTreeActions(this, actor, location, direction);
    }
}