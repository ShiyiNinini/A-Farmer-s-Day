package game.plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.CropAction;
import game.actions.WaterAction;
import game.actors.Status;
import game.lands.Soil;

/**
 * Abstract base class for all fruit-bearing trees.
 * This serves as the abstraction that the high-level FarmingManager depends on.
 * All operations are delegated to FarmingManager for centralized management.
 *
 * @author Shiyi Ni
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
    public abstract Item createFruit();

    /**
     * Waters this tree, potentially causing it to bear fruit.
     *
     * If the tree already has fruit, no additional watering is needed.
     * Otherwise, increments the water count and checks if the tree should now bear fruit.
     * Provides feedback on watering progress to the player.
     *
     * @param actor The actor performing the watering action
     * @return A string describing the result of the watering action
     */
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

    /**
     * Harvests fruit from this tree and/or chops it down, converting the location back to soil.
     * This method handles both harvesting (if fruit is present) and chopping down the tree.
     * The actor must have sufficient stamina to perform the action. If the tree has fruit,
     * it will be added to the actor's inventory before the tree is removed.
     * <p>
     * After cropping, the tree location is converted back to {@link Soil}, making the
     * land available for replanting.
     *
     * @param actor The actor performing the crop action
     * @param map The game map where the action is taking place
     * @return A string describing the result of the crop action
     */
    public String crop(Actor actor, GameMap map) {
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
        Location actorLocation = map.locationOf(actor);
        if (actorLocation != null) {
            for (Exit exit : actorLocation.getExits()) {
                if (exit.getDestination().getGround() == this) {
                    exit.getDestination().setGround(new Soil());
                }
            }
        }

        return actor + " chops the " + this + ".";
    }

    /**
     * Returns a list of actions that can be performed on this tree by the given actor.
     * <p>
     * Available actions depend on the actor's capabilities and the tree's current state:
     * <ul>
     *     <li>{@link WaterAction} - Available if actor has a watering can ({@link Status#CAN})
     *         and tree doesn't have fruit yet</li>
     *     <li>{@link CropAction} (chopping) - Available if actor has an axe ({@link Status#AXE})
     *         and tree doesn't have fruit</li>
     *     <li>{@link CropAction} (harvesting) - Available if actor has an axe and tree has fruit</li>
     * </ul>
     * </p>
     *
     * @param actor The actor who might perform actions on this tree
     * @param location The location of this tree
     * @param direction The direction from the actor to this tree (unused in current implementation)
     * @return An ActionList containing all valid actions the actor can perform on this tree
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();

        // Check if actor has watering can and tree can be watered
        boolean hasWateringCan = actor.hasCapability(Status.CAN);
        if (hasWateringCan && !hasFruit) {
            actions.add(new WaterAction(this, location));
        }

        // Check if actor has axe
        boolean hasAxe = actor.hasCapability(Status.AXE);
        if (hasAxe && !hasFruit) {
            actions.add(new CropAction(this, true)); // chopping
        }

        if (hasAxe && hasFruit) {
            actions.add(new CropAction(this, false)); // harvesting
        }

        return actions;
    }
}