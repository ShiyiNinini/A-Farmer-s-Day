package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Favorability;
import game.actions.FavorabilityDisplay;
import game.actions.FavorabilityManager;
import game.actions.GiveToAction;

/**
 * An abstract class representing NPCs with favorability system.
 * This class extends the base NPC class and implements the Favorability interface,
 * providing functionality for managing NPC's favorability towards other actors.
 * The favorability system allows NPCs to track their relationship with other actors
 * through a numerical value that can be modified by various interactions.
 *
 * @author Wanyue Li
 * @see NPC
 * @see Favorability
 * @see FavorabilityManager
 * @see FavorabilityDisplay
 */

public abstract class FavorabilityNPC extends NPC implements Favorability {
    private static final int MAX_FAVORABILITY = 100;
    private static final int MIN_FAVORABILITY = -100;
    private static final int REWARD_AMOUNT = 10;
    private static final int REWARD_THRESHOLD = 50;

    private int favorability;
    private final FavorabilityManager favorabilityManager;
    private final FavorabilityDisplay display;
    private Actor lastActor;

    /**
     * Constructor for the FavorabilityNPC class.
     * Initializes an NPC with favorability system capabilities.
     *
     * @param name        the name of the NPC
     * @param displayChar the character that will represent the NPC in the display
     * @param hitPoints   the NPC's starting hit points
     * @param randomBehaviour random behaviour of NPC
     */
    public FavorabilityNPC(String name, char displayChar, int hitPoints,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.favorability = 0;
        this.favorabilityManager = new FavorabilityManager();
        this.display = new FavorabilityDisplay();
    }

    /**
     * Gets the current favorability value of this NPC.
     *
     * @return the current favorability value
     */
    @Override
    public int getFavorability() {
        return favorability;
    }

    /**
     * Modifies the favorability value by the given amount.
     * The new value will be clamped between MIN_FAVORABILITY and MAX_FAVORABILITY.
     *
     * @param amount the amount to modify the favorability by (can be positive or negative)
     */
    @Override
    public void modifyFavorability(int amount) {
        int newFavorability = favorability + amount;
        if (newFavorability > MAX_FAVORABILITY) {
            favorability = MAX_FAVORABILITY;
        } else if (newFavorability < MIN_FAVORABILITY) {
            favorability = MIN_FAVORABILITY;
        } else {
            favorability = newFavorability;
        }
    }

    /**
     * Checks if the favorability has reached its maximum value.
     *
     * @return true if favorability is at or above MAX_FAVORABILITY
     */
    @Override
    public boolean isMaxFavorability() {
        return favorability >= MAX_FAVORABILITY;
    }

    /**
     * Checks if the favorability has reached its minimum value.
     *
     * @return true if favorability is at or below MIN_FAVORABILITY
     */
    @Override
    public boolean isMinFavorability() {
        return favorability <= MIN_FAVORABILITY;
    }

    /**
     * Handles the NPC's turn in the game.
     * If favorability is above the reward threshold, gives runes to the last actor who interacted.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Check if favorability is high enough to give reward
        if (favorability > REWARD_THRESHOLD && lastActor != null) {
            lastActor.addBalance(REWARD_AMOUNT);
            display.println(lastActor + " received " + REWARD_AMOUNT + " runes from " + this);
        }
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Defines the actions that other actors can perform on this NPC.
     * Includes the ability to give tradable items to this NPC.
     *
     * @param otherActor the Actor that might perform an action on this NPC
     * @param direction  the direction of the other Actor relative to this NPC
     * @param map        the game map
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        
        // Add give action for each tradable item in the actor's inventory
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Status.TRADABLE)) {
                actions.add(new GiveToAction(this, item, favorabilityManager, display));
            }
        }
        
        return actions;
    }

    /**
     * Sets the last actor who interacted with this NPC.
     *
     * @param actor the actor who last interacted with this NPC
     */
    public void setLastActor(Actor actor) {
        this.lastActor = actor;
    }

    /**
     * Gets the last actor who interacted with this NPC.
     *
     * @return the last actor who interacted with this NPC
     */
    public Actor getLastActor() {
        return lastActor;
    }

    /**
     * Returns a string representation of this NPC, including its favorability value.
     *
     * @return a string representation of this NPC
     */
    @Override
    public String toString() {
        return super.toString() + " " + display.formatFavorabilityDisplay(this);
    }
} 