package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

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
 * Created by:
 * @author Wanyue Li
 *
 * Modified by :
 * Najah Tasfia Zumana
 *
 */
public abstract class NPC extends Actor {
    protected ActionList actionList = new ActionList();

    protected List<Behaviour> behaviours = new ArrayList<>();
    protected final boolean randomBehaviour;
    private final Random rand = new Random();

    ////protected Map<Integer, Behaviour> behaviours = new TreeMap<>();
    //protected BehaviorSelector behaviorSelector;

    /**
     * Constructor for the NPC class.
     * Initializes an NPC with basic attributes.
     *
     * @param name        the name of the NPC
     * @param displayChar the character that will represent the NPC in the display
     * @param hitPoints   the NPC's starting hit points
     */
    public NPC(String name, char displayChar, int hitPoints,boolean randomBehaviour) {
        super(name, displayChar, hitPoints);
        this.randomBehaviour = randomBehaviour;
    }

    /**
     * Handles the NPC's turn in the game by selecting an action based on its behaviour.
     * The method determines which action the NPC will take during its turn. The behaviour
     * selection can be either sequential or random, depending on the {@code randomBehaviour}
     * flag set during the NPC's instantiation.
     *
     * If the NPC is set to choose a behaviour randomly, the method will gather all available
     * actions, including behaviour-based actions and dynamically assigned actions (such as those
     * added by subclasses). If any valid actions are found, one will be randomly selected to
     * execute. If no valid action is found, the NPC will perform the {@link DoNothingAction}.
     *
     * If the NPC is set to follow the standard behaviour sequence, the method will evaluate
     * each behaviour in order and execute the first valid action it finds. If no valid behaviour
     * is found, the NPC will again perform the {@link DoNothingAction}.
     *
     * @param actions    a collection of possible actions that can be performed by this Actor
     * @param lastAction the action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the {@link Action} to be performed by the NPC during this turn. If no valid action
     * is found, a {@link DoNothingAction} will be returned.
     */

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (randomBehaviour) {

            // Gather all possible actions from NPC itself
            ActionList availableActions = new ActionList();

            // Add behavior-based actions
            for (Behaviour behaviour : behaviours) {
                Action action = behaviour.getAction(this, map);
                if (action != null) {
                    availableActions.add(action);
                }
            }

            // Add dynamically assigned actions (registered by subclasses)
            availableActions.add(actionList);

            // Randomly select an action if available
            if (availableActions.size() > 0) {
                Action selectedAction = availableActions.get(rand.nextInt(availableActions.size()));
                return selectedAction;
            }

            return new DoNothingAction();
        }

        // Default sequential execution
        for (Behaviour behaviour : behaviours) {
            Action action = behaviour.getAction(this, map);
            if (action != null) {
                return action;
            }
        }

        return new DoNothingAction();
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
        ActionList actions = new ActionList();

        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(this, direction));
        }

        return actions;
    }
}
