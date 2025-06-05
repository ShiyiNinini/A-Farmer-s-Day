package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;

/**
 * An abstract class representing NPCs with attacking capabilities.
 * This class extends the base NPC class and adds combat-related functionality.
 * AttackNPC will automatically attack valid targets in adjacent locations during their turn.
 * If no valid targets are found, they will continue with their normal wandering behavior.
 * 
 * @see NPC
 * @see Weapon
 * @see AttackAction
 * @author Wanyue Li
 */
public abstract class AttackNPC extends NPC {
    /**
     * The weapon this NPC uses for attacks.
     * Can be either an item weapon or an intrinsic weapon.
     */
    protected Weapon weapon;

    /**
     * Constructor for the AttackNPC class.
     * Initializes an NPC with combat capabilities and HOSTILE_TO_ENEMY status.
     *
     * @param name        the name of the AttackNPC
     * @param displayChar the character that will represent the AttackNPC in the display
     * @param hitPoints   the AttackNPC's starting hit points
     */
    public AttackNPC(String name, char displayChar, int hitPoints,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,false);
        addCapability(Status.HOSTILE_TO_ENEMY);
    }

    /**
     * Handles the AttackNPC's turn in the game.
     * First checks surrounding locations for valid attack targets.
     * If a valid target is found, performs an attack action.
     * If no valid target is found, continues with normal wandering behavior.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed - either an attack or wandering action
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        // Check if surrounding have attack target
        Location location = map.locationOf(this);
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                if (canAttack(target)) {
                    return new AttackAction(target, "around", weapon);
                }
            }
        }
        // If there is no target, keep wander moving
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Determines whether a given actor is a valid attack target.
     * This method must be implemented by concrete subclasses to define their specific targeting behavior.
     *
     * @param target the potential target Actor
     * @return true if the target can be attacked, false otherwise
     */
    protected abstract boolean canAttack(Actor target);
}
