package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAbility;
import game.actions.ConsumeAction;

/**
 * Abstract base class for all fruit items in the game.
 * Fruits are consumable items that can restore stamina and health to actors.
 * This class implements the {@link game.actions.ConsumeAbility} interface,
 * allowing fruits to be consumed by actors if they are present in the actor's inventory.
 * Subclasses should define specific types of fruit and their effects.
 *
 * @author Shyi Ni
 */
public abstract class Fruit extends Item implements ConsumeAbility {
    
    /**
     * Constructor for Fruit.
     * 
     * @param name The name of the fruit
     * @param displayChar The character representing the fruit
     */
    public Fruit(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Determines if the actor can consume this fruit at the given location.
     * Fruits can always be consumed if they are present in the actor's inventory.
     *
     * @param actor The actor attempting to consume the fruit
     * @param location The location where the consumption is attempted
     * @return true if the fruit is in the actor's inventory, false otherwise
     */
    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.getItemInventory().contains(this); // Fruits can always be consumed
    }

    /**
     * Returns a description of what happens when the actor consumes this fruit.
     * This method may be overridden by subclasses to provide specific consumption effects.
     *
     * @param actor The actor performing the consumption
     * @param location The location where the consumption occurs
     * @return A string describing the result of the consumption
     */
    @Override
    public String canConsume(Actor actor, Location location) {
        return canConsume(actor, location);
    }

    /**
     * Returns a list of actions that can be performed on this fruit by the given actor.
     * Adds a {@link game.actions.ConsumeAction} to the list of allowable actions,
     * enabling the actor to consume the fruit.
     *
     * @param owner The actor who owns the fruit
     * @param map The game map where the action occurs
     * @return An ActionList containing all valid actions for this fruit
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }
}