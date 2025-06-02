package game.creatures;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;

import game.actors.NPC;
import game.actors.Status;
import game.items.GoldenEgg;

/**
 * A special type of NPC called GoldenBeetle that can both produce items and be consumed by actors.
 * <p>
 * GoldenBeetle can:
 * <ul>
 *     <li>Lay golden eggs after a fixed number of turns</li>
 *     <li>Follow actors with the FOLLOWABLE status</li>
 *     <li>Be consumed by FARMER actors, granting health and money</li>
 * </ul>
 *
 * Implements {@link ProduceAbility} and {@link ConsumeAbility}.
 * @author Najah Zumana
 */
public class GoldenBeetle extends NPC implements ProduceAbility, ConsumeAbility {
    /**
     * Counter for the number of turns passed.
     */
    private int turnCount = 0;

    /**
     * Maximum number of turns before laying an egg.
     */
    private static final int MAX_TURN_COUNT = 5;

    /**
     * The actor the beetle will follow.
     */
    private Actor followTarget;

    /**
     * Indicates whether the beetle is currently following an actor.
     */
    private boolean isFollowing = false;

    /**
     * Constructor for GoldenBeetle.
     *
     * @param name        the name of the GoldenBeetle
     * @param displayChar the character to display on the map
     * @param hitPoints   the starting hit points of the beetle
     * @author Najah Zumana
     */
    public GoldenBeetle(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.behaviours.add(new WanderBehaviour());
    }

    /**
     * Checks whether it is time to produce an offspring.
     *
     * @param actor    the actor performing the check
     * @param location the location of the actor
     * @return true if the beetle can produce an egg this turn
     * @author Najah Zumana
     */
    @Override
    public boolean offSpring(Actor actor, Location location) {
        turnCount++;
        if (turnCount >= MAX_TURN_COUNT) {
            turnCount = 0;
            return true;
        }
        return false;
    }

    /**
     * Produces a golden egg at the current location.
     *
     * @param actor    the actor performing the action
     * @param location the location to add the egg
     * @return description of the action
     * @author Najah Zumana
     */
    @Override
    public String canProduction(Actor actor, Location location) {
        GoldenEgg goldenEgg = new GoldenEgg();
        location.addItem(goldenEgg);
        return actor + " laid a golden beetle egg.";
    }

    /**
     * Defines the GoldenBeetle's behavior each turn:
     * <ul>
     *     <li>If it's time, lays a golden egg</li>
     *     <li>Follows any actor with FOLLOWABLE status nearby</li>
     *     <li>Otherwise defers to NPC default behavior</li>
     * </ul>
     *
     * @param actions    list of possible actions
     * @param lastAction previous action
     * @param map        game map
     * @param display    game display
     * @return the selected action for the turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Location currentLocation = map.locationOf(this);

        if (this.offSpring(this, currentLocation)) {
            return new ProduceAction(this);
        }

        if (isFollowing && followTarget != null && map.contains(followTarget)) {
            FollowBehaviour followBehaviour = new FollowBehaviour(followTarget);
            Action followAction = followBehaviour.getAction(this, map);
            if (followAction != null) {
                return followAction;
            }
        }

        /*
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (map.isAnActorAt(destination)) {
                Actor actor = map.getActorAt(destination);
                if (actor.hasCapability(Status.FOLLOWABLE)) {
                    followTarget = actor;
                    isFollowing = true;
                    FollowBehaviour followBehaviour = new FollowBehaviour(followTarget);
                    Action followAction = followBehaviour.getAction(this, map);
                    if (followAction != null) {
                        return followAction;
                    }
                }
            }
        }

         */

        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Determines if this GoldenBeetle can be consumed by the specified actor.
     * Only FARMERs can consume, and only if there's a valid destination around.
     *
     * @param actor    the actor attempting to consume
     * @param location the beetle's current location
     * @return true if the beetle can be consumed
     */
    @Override
    public boolean ifConsume(Actor actor, Location location) {
        for (Exit exit : location.getExits()) {
            if (exit.getDestination().canActorEnter(this) && actor.hasCapability(Status.FARMER)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Applies the effects of consumption:
     * <ul>
     *     <li>Increases the actor's health by 15</li>
     *     <li>Adds $1000 to their balance</li>
     *     <li>Removes the beetle from the game</li>
     * </ul>
     *
     * @param actor    the actor consuming
     * @param location the beetle's current location
     * @return description of the consumption
     */
    @Override
    public String canConsume(Actor actor, Location location) {
        actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 15);
        actor.addBalance(1000);
        location.map().removeActor(this);
        return actor + " consumed the golden beetle, gaining stamina and money.";
    }

    /**
     * Returns a list of actions that another actor can perform on this beetle.
     * Adds a {@link ConsumeAction} to the default list.
     *
     * @param otherActor the actor interacting with this beetle
     * @param direction  direction of the beetle relative to the actor
     * @param map        the game map
     * @return a list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actionList = super.allowableActions(otherActor, direction, map);

        actionList.add(new ConsumeAction(this));

        Location currentLocation = map.locationOf(this);

        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (map.isAnActorAt(destination)) {
                Actor actor = map.getActorAt(destination);
                if (actor.hasCapability(Status.FOLLOWABLE)) {
                    followTarget = actor;
                    isFollowing = true;
                    break;
                    //FollowBehaviour followBehaviour = new FollowBehaviour(followTarget);
                   // Action followAction = followBehaviour.getAction(this, map);
                    //if (followAction != null) {
                        //return followAction;
                    //}
                }
            }
        }

        return actionList;
    }
}
