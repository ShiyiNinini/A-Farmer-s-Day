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
import game.plants.AppleTree;
import game.actions.*;
import game.actors.NPC;
import game.actors.Status;
import game.lands.Inheritree;
import game.items.OmenSheepEgg;


/**
 * A special creature in the game that has the ability to transform surrounding ground into Inheritree.
 * When activated with a talisman, it can create Inheritree on adjacent non-wall and non-floor locations.
 * @author Yang Derun
 */
public class OmenSheep extends NPC implements RecoverAbility,ProduceAbility {
    protected GameTime gameTime;
    private int turnCount= 0;
    private static final int MAX_TURN_COUNT = 7;
    /**
     * Constructor for OmenSheep.
     * Initializes the sheep with a name, display character, hit points, game time, and recovery ability.
     * The OmenSheep is equipped with wandering behavior and the ability to recover (transform terrain).
     *
     * @param name           the name of the OmenSheep
     * @param displayChar    the character that will represent the OmenSheep in the display
     * @param hitPoints      the OmenSheep's starting hit points
     * @param gameTime       the initial game time for this OmenSheep's lifespan
     * @param randomBehaviour whether this OmenSheep should exhibit random behavior patterns
     */
    public OmenSheep(String name, char displayChar, int hitPoints, int gameTime,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.behaviours.add(new WanderBehaviour());
        this.gameTime = new GameTime(gameTime);
    }

    /**
     * Implements the recovery ability of the OmenSheep.
     * When activated with a talisman, it transforms surrounding ground into Inheritree where possible.
     * The transformation only occurs on ground that is neither a blocker (like walls) nor walkable (like floors).
     * This allows the OmenSheep to convert natural terrain like soil or blight into beneficial Inheritree.
     *
     * @param actor the actor who activated the recovery ability (typically the player using a talisman)
     * @param map   the game map where the action is taking place
     * @return a string describing the result of the action
     */
    @Override
    public String recover(Actor actor, GameMap map) {
        Location sheepLocation = map.locationOf(this);
        for (Exit exit : sheepLocation.getExits()){
            Location nextLocation = exit.getDestination();
            Ground ground = nextLocation.getGround();
            if (!ground.hasCapability(Status.BLOCKER) && !ground.hasCapability(Status.WALKABLE)){
                nextLocation.setGround(new Inheritree());
            }
        }
        return actor + "use talisman to omen sheep";
    }

    /**
     * Defines the OmenSheep's behavior during each turn.
     * The OmenSheep will:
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
     * Determines if the OmenSheep is ready to produce offspring.
     * The OmenSheep produces offspring every MAX_TURN_COUNT turns (7 turns).
     * This method tracks the turn count and resets it when offspring production occurs.
     *
     * @param actor    the actor (this OmenSheep) attempting to produce offspring
     * @param location the location where the production is attempted
     * @return true if the OmenSheep is ready to produce offspring, false otherwise
     */
    @Override
    public boolean offSpring(Actor actor, Location location) {
        turnCount++;
        if(turnCount >= MAX_TURN_COUNT){
            turnCount = 0;
            return true;
        }
        return false;
    }

    /**
     * Handles the actual production of offspring.
     * Creates an OmenSheepEgg at the current location with the same random behavior setting.
     * The egg will eventually hatch into a new OmenSheep.
     *
     * @param actor    the actor (this OmenSheep) performing the production
     * @param location the location where the egg will be placed
     * @return a string describing the production result
     */
    @Override
    public String canProduction(Actor actor, Location location) {
        OmenSheepEgg omenSheepEgg = new OmenSheepEgg(this.randomBehaviour);
        location.addItem(omenSheepEgg);
        return actor + " laid an Omen Sheep egg.";
    }

    /**
     * Defines the actions that other actors can perform on this OmenSheep.
     * If the other actor has the RECOVER_ABILITY capability (like having a talisman),
     * they can perform a RecoverAction to activate the OmenSheep's terrain transformation ability.
     *
     * @param otherActor the actor that might perform an action on this OmenSheep
     * @param direction  the direction of the other actor relative to this OmenSheep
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
     * Handles what happens when the OmenSheep dies.
     * Drops an Apple Seed at its location before being removed from the map.
     *
     * @param actor the actor who killed this OmenSheep
     * @param map   the game map where the death occurred
     * @return a string describing what happened
     */
    @Override
    public String unconscious(Actor actor, GameMap map) {
        Location currentLocation = map.locationOf(this);
        currentLocation.addItem(AppleTree.createAppleSeed());
        map.removeActor(this);
        return this + " met their demise in the hand of " + actor + " and dropped an Apple Seed.";
    }
}

