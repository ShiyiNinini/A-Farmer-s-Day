package game.creatures;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.plants.BananaTree;
import game.actions.*;
import game.actors.NPC;
import game.actors.Status;


/**
 * A special creature in the game that has the ability to extend its existence time.
 * When activated with a talisman, it can reduce its game time counter.
 * @author Yang Derun
 */
public class SpiritGoats extends NPC implements RecoverAbility, ProduceAbility {
    protected GameTime gameTime;
    /**
     * Constructor for SpiritGoats.
     * Initializes the goat with a name, display character, hit points, game time, and recovery ability.
     * The SpiritGoats is equipped with wandering behavior and the ability to recover and produce offspring.
     *
     * @param name            the name of the SpiritGoats
     * @param displayChar     the character that will represent the SpiritGoats in the display
     * @param hitPoints       the SpiritGoats's starting hit points
     * @param gameTime        the initial game time for this SpiritGoats's lifespan
     * @param randomBehaviour whether this SpiritGoats should exhibit random behavior patterns
     */
    public SpiritGoats(String name, char displayChar, int hitPoints, int gameTime,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.behaviours.add(new WanderBehaviour());
        this.gameTime  = new GameTime(gameTime);
    }

    /**
     * Determines if the SpiritGoats can produce offspring at the current location.
     * The SpiritGoats can only produce offspring when there is at least one adjacent location
     * with ground that has the GRACE_ENTITIES capability (like Inheritree).
     * This ensures that offspring are only produced in beneficial environments.
     *
     * @param actor    the actor (this SpiritGoats) attempting to produce offspring
     * @param location the location where the production is attempted
     * @return true if there is an adjacent location with GRACE_ENTITIES capability, false otherwise
     */
    @Override
    public boolean offSpring(Actor actor, Location location) {
        for (Exit exit : location.getExits()) {
            Location nextLocation = exit.getDestination();
            Ground ground = nextLocation.getGround();
            if (ground.hasCapability(Status.GRACE_ENTITIES)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Handles the actual production of offspring.
     * If the conditions for offspring production are met, this method searches for an empty
     * adjacent location that is not blocked (like walls) and places a new SpiritGoats there.
     * The new SpiritGoats inherits the same random behavior setting as its parent.
     *
     * @param actor    the actor (this SpiritGoats) performing the production
     * @param location the location where the production is attempted
     * @return a string describing the production result
     */
    @Override
    public String canProduction(Actor actor, Location location) {
        if (this.offSpring(actor, location)){
            for (Exit exit: location.getExits()){
                Location nextLocation = exit.getDestination();
                if(!nextLocation.containsAnActor() && !nextLocation.getGround().hasCapability(Status.BLOCKER)){
                    SpiritGoats newGoats = new SpiritGoats("Spirit Goat", 'y', 50, 10,this.randomBehaviour);
                    nextLocation.addActor(newGoats);
                    return actor + " produced a new Spirit Goat.";
                }
            }
            return actor + " tried to produce a Spirit Goat but found no empty space.";
        }
        return "Spirit Goat production new Spirit Goat.";
    }

    /**
     * Implements the recovery ability of the SpiritGoats.
     * When activated with a talisman, it reduces its game time counter by 1, effectively
     * extending the SpiritGoats's lifespan. This allows the creature to live longer
     * and continue producing offspring or providing other benefits.
     *
     * @param actor the actor who activated the recovery ability (typically the player using a talisman)
     * @param map   the game map where the action is taking place
     * @return a string describing the result of the action
     */
    @Override
    public String recover(Actor actor, GameMap map) {
        gameTime.resetGameTime(-1);
        return actor + "use talisman to omen sheep";
    }

    /**
     * Defines the SpiritGoats's behavior during each turn.
     * The SpiritGoats will:
     * 1. Check if its game time has expired and do nothing if so
     * 2. Check if it can produce offspring and do so if conditions are met
     * 3. Otherwise, perform standard NPC behavior (like wandering)
     *
     * @param actions    the list of possible actions for this turn
     * @param lastAction the action performed in the previous turn
     * @param map        the game map
     * @param display    the display for showing game information
     * @return the action to be performed this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (gameTime.turnTimer(this, map)){
            return new DoNothingAction();
        }

        if (this.offSpring(this, map.locationOf(this))) {
            actionList.add(new ProduceAction(this));
            return new ProduceAction(this);
        }
        return super.playTurn(actions, lastAction, map, display);
    }

    /**
     * Defines the actions that other actors can perform on this SpiritGoats.
     * If the other actor has the RECOVER_ABILITY capability (like having a talisman),
     * they can perform a RecoverAction to extend the SpiritGoats's lifespan.
     *
     * @param otherActor the actor that might perform an action on this SpiritGoats
     * @param direction  the direction of the other actor relative to this SpiritGoats
     * @param map        the game map
     * @return list of allowable actions that the other actor can perform
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        if(otherActor.hasCapability(Ability.RECOVER_ABILITY)){
            ActionList actions = new ActionList();
            actions.add(new RecoverAction(this));
            return actions;
        }
        return super.allowableActions(otherActor, direction, map);
    }

    /**
     * Handles what happens when the SpiritGoats dies.
     * Drops a Banana Seed at its location before being removed from the map.
     *
     * @param actor the actor who killed this SpiritGoats
     * @param map   the game map where the death occurred
     * @return a string describing what happened
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        currentLocation.addItem(BananaTree.createBananaSeed());
        map.removeActor(this);
        return this + " met their demise in the hand of " + actor + " and dropped a Banana Seed.";
    }
}
