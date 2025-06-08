package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.FavorabilityNPC;

/**
 * An action that allows an actor to give an item to an NPC with favorability system.
 * This action handles the process of transferring an item from one actor to another,
 * calculating and applying the resulting favorability change, and displaying the outcome.
 *
 * @author Wanyue Li
 * @see Action
 * @see FavorabilityNPC
 * @see FavorabilityManager
 * @see FavorabilityDisplay
 */
public class GiveToAction extends Action {
    /** The NPC who will receive the item */
    private final FavorabilityNPC target;

    /** The item to be given */
    private final Item item;

    /** Manager for calculating favorability changes */
    private final FavorabilityManager favorabilityManager;

    /** Formatter for displaying favorability-related messages */
    private final FavorabilityDisplay display;

    /**
     * Constructor for GiveToAction.
     * Initializes the action with the target NPC, item to give,
     * and necessary managers for favorability calculations and display.
     *
     * @param target the NPC who will receive the item
     * @param item the item to be given
     * @param favorabilityManager the manager for calculating favorability changes
     * @param display the formatter for favorability messages
     */
    public GiveToAction(FavorabilityNPC target, Item item, FavorabilityManager favorabilityManager, FavorabilityDisplay display) {
        this.target = target;
        this.item = item;
        this.favorabilityManager = favorabilityManager;
        this.display = display;
    }

    /**
     * Executes the give action.
     * Removes the item from the actor's inventory, calculates and applies the favorability change,
     * and returns a formatted message describing the result.
     *
     * @param actor the actor performing the action
     * @param map the game map
     * @return a string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Remove item from actor's inventory
        actor.removeItemFromInventory(item);

        // Calculate and apply favorability change
        int change = favorabilityManager.calculateFavorabilityChange(item);
        target.modifyFavorability(change);

        // Set the actor as the last actor to interact with the NPC
        target.setLastActor(actor);

        return display.formatGiftResult(target, item, change);
    }

    /**
     * Returns a description of this action for the menu.
     * Shows who is giving what to whom.
     *
     * @param actor the actor performing the action
     * @return a string describing the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " gives " + item + " to " + target;
    }
} 