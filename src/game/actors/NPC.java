package game.actors;

import edu.monash.fit2099.demo.huntsman.AttackAction;
import edu.monash.fit2099.demo.huntsman.WanderBehaviour;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.ListenToAction;

import java.util.ArrayList;
import java.util.List;

/**
 * An abstract class representing a Non-Player Character (NPC) in the game.
 * This class serves as a base for all NPCs in the game, providing common functionality
 * such as wandering behavior and basic actions.
 * NPCs can have the following characteristics:
 * <ul>
 *   <li>Autonomous movement (implemented through WanderBehaviour)</li>
 *   <li>Can be attacked by players (if they have HOSTILE_TO_ENEMY capability)</li>
 *   <li>Can engage in dialogue (if they have SPEAK_ABILITY capability)</li>
 * </ul>
 * 
 * @author Wanyue Li
 */
public abstract class NPC extends Actor {
    protected List<Behaviour> behaviours = new ArrayList<>();
    /**
     * Constructor for the NPC class.
     * Initializes an NPC with basic attributes.
     *
     * @param name        the name of the NPC
     * @param displayChar the character that will represent the NPC in the display
     * @param hitPoints   the NPC's starting hit points
     */
    public NPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Handles the NPC's turn in the game.
     * Implements basic wandering behavior.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (Behaviour behaviour : behaviours) {
            Action action = behaviour.getAction(this, map);
            if (action != null)
                return action;
        }
        return playTurn(actions, lastAction, map, display);
    }

    /**
     * Defines the actions that other actors can perform on this NPC.
     * Includes:
     * <ul>
     *   <li>Attack action if the other actor has HOSTILE_TO_ENEMY capability</li>
     *   <li>Dialogue interaction if this NPC has SPEAK_ABILITY capability</li>
     * </ul>
     *
     * @param otherActor the Actor that might perform an action on this NPC
     * @param direction  the direction of the other Actor relative to this NPC
     * @param map        the game map
     * @return list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        return actions;
    }
}
