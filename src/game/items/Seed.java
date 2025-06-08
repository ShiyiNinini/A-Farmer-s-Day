package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.PlantAction;
import game.actions.Plantable;
import game.actors.Status;

/**
 * An abstract base class for all seed types in the game.
 * Seeds can be planted to create various types of ground.
 * @author Yang Derun
 */
public class Seed extends Item implements Plantable {
    private final int staminaCost;
    private final int healthCost;
    private final Ground plantType;

    /**
     * Constructor for Seed.
     * Creates a new seed item that can be planted to transform ground into a specific type.
     * The seed is portable and can be carried in an actor's inventory.
     *
     * @param name         the name of the seed (e.g., "Apple Seed", "Banana Seed")
     * @param displayChar  the character that represents this seed in the display
     * @param plantType    the type of ground this seed will create when planted
     * @param staminaCost  the amount of stamina required to plant this seed
     * @param healthCost   the amount of health lost when planting this seed (0 if no health cost)
     */
    public Seed(String name, char displayChar, Ground plantType, int staminaCost, int healthCost) {
        super(name, displayChar, true);
        this.plantType = plantType;
        this.staminaCost = staminaCost;
        this.healthCost = healthCost;
    }

    /**
     * Plants this seed at the specified location.
     * This method performs the following actions in order:
     * 1. Transforms the ground at the location to the seed's plant type
     * 2. Applies health cost to the actor if any
     * 3. Removes the seed from the actor's inventory
     * 4. Decreases the actor's stamina by the required amount
     *
     * @param location the location where the seed will be planted
     * @param actor    the actor who is planting the seed
     */
    @Override
    public void plant(Location location, Actor actor) {
        // Transform the ground to the new plant type
        location.setGround(plantType);

        // Apply health cost if any
        if (healthCost > 0) {
            actor.hurt(healthCost);
        }

        // Remove the seed from inventory as it has been consumed
        actor.removeItemFromInventory(this);

        // Decrease stamina for the planting effort
        actor.modifyAttribute(BaseActorAttributes.STAMINA,
                ActorAttributeOperations.DECREASE, staminaCost);
    }

    /**
     * Returns the list of actions that the owner of this seed can perform.
     * The seed can only be planted on ground that has the PLANTABLE capability (like soil).
     * If the current ground is not plantable, no planting action will be available.
     *
     * @param owner the actor who owns this seed
     * @param map   the game map where the owner is located
     * @return a list of allowable actions, containing PlantAction if on plantable ground
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        Location actorLocation = map.locationOf(owner);

        // Only add plant action if on plantable ground (like soil)
        if (actorLocation.getGround().hasCapability(Status.PLANTABLE)) {
            actionList.add(new PlantAction(this));
        }
        return actionList;
    }
}
