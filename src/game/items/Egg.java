package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAbility;
import game.actions.ConsumeAction;
import game.actions.HatchingCondition;

/**
 * The {@code Egg} class represents an item that can hatch under certain conditions
 * and can also be consumed by an {@link Actor}. It uses a {@link HatchingCondition}
 * to determine when the egg will hatch.
 * <p>
 * The egg is also consumable by actors, offering a simple consumption mechanic
 * that removes the egg from the actor's inventory upon consumption.
 * </p>
 *
 *@author Yang Derun
 */
public class Egg extends Item implements ConsumeAbility {
    /**
     * The hatching condition for this egg, which determines when it will hatch.
     */
    protected HatchingCondition hatchingCondition;

    /**
     * Constructor for the Egg.
     *
     * @param name               the name of this item
     * @param displayChar        the character used to represent this item when on the ground
     * @param portable           true if the item can be picked up, false otherwise
     * @param hatchingCondition  the condition that governs when this egg will hatch
     */
    public Egg(String name, char displayChar, boolean portable, HatchingCondition hatchingCondition) {
        super(name, displayChar, portable);
        this.hatchingCondition = hatchingCondition;
    }
    /**
     * Checks if the egg can be consumed by the given actor.
     * <p>
     * The egg can only be consumed if it is present in the actor's inventory.
     * </p>
     *
     * @param actor    the actor attempting to consume the egg
     * @param location the current location of the actor
     * @return true if the egg is in the actor's inventory, false otherwise
     */

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.getItemInventory().contains(this);
    }
    /**
     * Executes the consumption of the egg.
     * <p>
     * Removes the egg from the actor's inventory and returns a description.
     * </p>
     *
     * @param actor    the actor consuming the egg
     * @param location the current location of the actor
     * @return a string describing the consumption
     */

    @Override
    public String canConsume(Actor actor, Location location) {
        actor.removeItemFromInventory(this);
        return actor + "consume finished!";
    }
    /**
     * Returns a list of actions that can be performed on this egg by its owner.
     * <p>
     * Adds a {@link ConsumeAction} that allows the owner to consume the egg.
     * </p>
     *
     * @param owner the actor who owns the egg
     * @param map   the current game map
     * @return a list of allowable actions
     */

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }
    /**
     * Called every turn while the egg is on the ground.
     * <p>
     * Triggers the {@link HatchingCondition}'s tick method to potentially progress
     * or trigger the hatching process.
     * </p>
     *
     * @param currentLocation the location where the egg currently resides
     */

    @Override
    public void tick(Location currentLocation) {
        hatchingCondition.tick(currentLocation, this);
    }
}