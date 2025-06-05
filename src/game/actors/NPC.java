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
 * @author Wanyue Li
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
     * Handles the NPC's turn in the game.
     * Implements basic behavior.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed
     */

    /*
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (randomBehaviour) {
            System.out.println("[DEBUG] " + this.getClass().getSimpleName() + " is choosing a RANDOM action.");

            // Create a list of all available actions: behaviours + class-specific actions
            List<Action> allPossibleActions = new ArrayList<>();

            // Add actions from behaviors
            for (Behaviour behaviour : behaviours) {
                Action action = behaviour.getAction(this, map);
                if (action != null) {
                    allPossibleActions.add(action);
                }
            }



            // If valid actions exist, pick one at random
            if (!allPossibleActions.isEmpty()) {
                Action selectedAction = allPossibleActions.get(rand.nextInt(allPossibleActions.size()));
                System.out.println("[DEBUG] Selected Action: " + selectedAction.getClass().getSimpleName());
                return selectedAction;
            }

            System.out.println("[DEBUG] No valid action found. Doing nothing.");
            return new DoNothingAction(); // No valid action → do nothing
        }

        // Default sequential behavior execution
        System.out.println("[DEBUG] " + this.getClass().getSimpleName() + " is executing behaviors SEQUENTIALLY.");
        for (Behaviour behaviour : behaviours) {
            Action action = behaviour.getAction(this, map);
            if (action != null) {
                System.out.println("[DEBUG] Executing Behavior: " + behaviour.getClass().getSimpleName());
                return action;
            }
        }

        System.out.println("[DEBUG] No valid behavior found. Doing nothing.");
        return new DoNothingAction();
    }
    */

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (randomBehaviour) {
            System.out.println("[DEBUG] " + this.getClass().getSimpleName() + " is choosing a RANDOM action.");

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
                System.out.println("[DEBUG] Selected Action: " + selectedAction.menuDescription(this));
                return selectedAction;
            }

            System.out.println("[DEBUG] No valid action found. Doing nothing.");
            return new DoNothingAction();
        }

        // Default sequential execution
        for (Behaviour behaviour : behaviours) {
            Action action = behaviour.getAction(this, map);
            if (action != null) {
                return action;
            }
        }



        System.out.println("[DEBUG] No valid behavior found. Doing nothing.");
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
