package game.creature;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.AttackAction;
import game.action.RecoverAbility;
import game.action.WanderBehaviour;
import game.actors.Status;

/**
 * An abstract class representing a creature in the game.
 * This class serves as a base for all creatures in the game, providing common functionality
 * such as wandering behavior and time-based actions.
 */
public abstract class NPC extends Actor implements RecoverAbility {
    /**
     * Constructor for the Creature class.
     * Initializes a creature with a name, display character, hit points, and game time.
     *
     * @param name        the name of the Creature
     * @param displayChar the character that will represent the Creature in the display
     * @param hitPoints   the Creature's starting hit points
     */
    public NPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Handles the creature's turn in the game.
     * Implements wandering behavior and checks if the creature's time limit has been reached.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        WanderBehaviour wanderBehaviour = new WanderBehaviour();
        return wanderBehaviour.getAction(this, map);
    }

    /**
     * Returns a list of actions that can be performed on this creature by another actor.
     * If the other actor is hostile, adds an attack action to the list.
     *
     * @param otherActor the Actor that might be performing attack
     * @param direction  String representing the direction of the other Actor
     * @param map        current GameMap
     * @return a list of Actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map){
        ActionList actionList = new ActionList();
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)){
            actionList.add(new AttackAction(this, direction));
        }
        return actionList;
    }
}
