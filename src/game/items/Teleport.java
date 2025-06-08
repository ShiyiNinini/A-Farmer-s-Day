package game.items;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

/**
 * Represents a teleportation item that allows an actor to move from one location to another.
 * The Teleport class extends the {@link Item} class and adds teleportation functionality
 * by allowing an actor to teleport to a different location when interacting with it.
 *
 * <p>The Teleport class contains a single teleportation action, which is executed when the
 * actor interacts with the teleport item. The teleport action moves the actor to the specified
 * destination on a different game map.</p>
 *
 * @see Item
 * @author Najah Tasfia Zumana
 */
public class Teleport extends Item {

    /**
     * The action that handles teleporting an actor to a new location.
     */
    private Action teleportAction;

    /**
     * Constructs a Teleport object with the specified name, display character, and portability.
     * This constructor initializes the teleportation item by calling the constructor of the
     * {@link Item} class to set the common item attributes such as name, display character,
     * and portability.
     *
     * @param name the name of the teleport item.
     * @param displayChar the character that will represent the teleport item on the game map.
     * @param portable a boolean indicating whether the teleport item is portable by the player.
     */
    public Teleport(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Adds a teleportation action to the Teleport item. This action is executed when the actor
     * interacts with the teleport item and moves the actor to a specified destination.
     *
     * @param newAction the action that defines the teleportation logic, moving the actor to a
     *                  new location.
     */
    public void addTeleportAction(Action newAction) {
        this.teleportAction = newAction;
    }

    /**
     * Returns a list of actions that can be performed with this Teleport item at the specified
     * location. This method overrides the {@link Item#allowableActions(Location)} method to
     * include the teleportation action, allowing actors to teleport when interacting with this
     * item.
     *
     * @param location the location where the teleport item is located.
     * @return an {@link ActionList} containing all actions available to be performed on the
     *         Teleport item, including the teleportation action.
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = super.allowableActions(location);
        actions.add(teleportAction);
        return actions;
    }
}
