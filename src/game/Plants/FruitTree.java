package game.Plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.HarvestAction;
import game.actions.WaterAction;
import game.actors.Status;
import game.lands.Soil;

/**
 * Abstract base class for all fruit-bearing trees.
 * This serves as the abstraction that the high-level FarmingManager depends on.
 * All operations are delegated to FarmingManager for centralized management.
 *
 * @author Assistant
 */
public abstract class FruitTree extends Ground implements Waterable, Pickable {
    private int waterCount = 0;
    boolean hasFruit = false;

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
    public String water(Actor actor) {
        if (hasFruit) {
            return "The " + this + " already has fruit!";
        }

        waterCount++;
        if (waterCount >= this.getRequiredWaterCount()) {
            hasFruit = true;
            return actor + " waters the " + this + ". The tree now bears fruit!";
        } else {
            int remaining = this.getRequiredWaterCount() - waterCount;
            return actor + " waters the " + this + ". (" + waterCount + "/" +
                    this.getRequiredWaterCount() + " waterings) [" + remaining + " more needed]";
        }
    }

    public String harvest(Actor actor, GameMap map) {
        int staminaCost = this.getHarvestStaminaCost();

        if (actor.getAttribute(BaseActorAttributes.STAMINA) < staminaCost) {
            return actor + " doesn't have enough stamina to harvest from " + this + "!";
        }

        if (hasFruit) {
            Item fruit = this.createFruit();
            actor.addItemToInventory(fruit);
        }

        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, staminaCost);

        // Convert back to soil and remove from management
        Location treeLocation = map.locationOf(actor);
        if (treeLocation != null) {
            treeLocation.setGround(new Soil());
        }

        return actor + " harvests the " + this + ".";
    }

    public int getWaterCount() {
        return waterCount;
    }

    /**
     * Get farming tip for a FruitTree.
     */
    public String getFarmingTip(FruitTree tree) {

        if (waterCount == 0) {
            return "Tip: Start watering this tree to help it grow!";
        } else if (waterCount < tree.getRequiredWaterCount()) {
            int needed = tree.getRequiredWaterCount() - waterCount;
            return "Tip: " + needed + " more waterings needed for fruit!";
        } else {
            return "Tip: This tree is ready to harvest!";
        }
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();

        if (direction.isEmpty()) {
            return actions;
        }

        // Check if actor has watering can and tree can be watered
        boolean hasWateringCan = actor.hasCapability(Status.CAN);
        if (hasWateringCan && !hasFruit) {
            actions.add(new WaterAction(this, location));
        }

        // Check if actor has axe
        boolean hasAxe = actor.hasCapability(Status.AXE);
        if (hasAxe && !hasFruit) {
            actions.add(new HarvestAction(this, true)); // chopping
        }

        if (hasAxe && hasFruit) {
            actions.add(new HarvestAction(this, false)); // harvesting
        }

        return actions;
    }
}