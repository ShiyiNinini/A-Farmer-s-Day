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
import game.lands.Inheritree;
import game.items.OmenSheepEgg;
import game.lands.LandStatus;

/**
 * A special creature in the game that has the ability to transform surrounding ground into Inheritree.
 * When activated with a talisman, it can create Inheritree on adjacent non-wall and non-floor locations.
 */
public class OmenSheep extends NPC implements RecoverAbility,ProduceAbility {
    protected GameTime gameTime;
    private int turnCount= 0;
    private static final int MAX_TURN_COUNT = 7;
    /**
     * Constructor for OmenSheep.
     * Initializes the sheep with a name, display character, hit points, and recovery ability.
     *
     * @param name        the name of the OmenSheep
     * @param displayChar the character that will represent the OmenSheep in the display
     * @param hitPoints   the OmenSheep's starting hit points
     */
    public OmenSheep(String name, char displayChar, int hitPoints, int gameTime,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.behaviours.add(new WanderBehaviour());
        this.gameTime = new GameTime(gameTime);
    }

    /**
     * Implements the recovery ability of the OmenSheep.
     * When activated, it transforms surrounding ground into Inheritree where possible.
     *
     * @param actor the actor who activated the recovery ability
     * @param map   the game map where the action is taking place
     * @return a string describing the result of the action
     */
    @Override
    public String recover(Actor actor, GameMap map) {
        Location sheepLocation = map.locationOf(this);
        for (Exit exit : sheepLocation.getExits()){
            Location nextLocation = exit.getDestination();
            Ground ground = nextLocation.getGround();
            if (!ground.hasCapability(LandStatus.WALL) && !ground.hasCapability(LandStatus.FLOOR)){
                nextLocation.setGround(new Inheritree());
            }
        }
        return actor + "use talisman to omen sheep";
    }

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


    @Override
    public boolean offSpring(Actor actor, Location location) {
        turnCount++;
        if(turnCount >= MAX_TURN_COUNT){
            turnCount = 0;
            return true;
        }
        return false;
    }

    @Override
    public String canProduction(Actor actor, Location location) {
        OmenSheepEgg omenSheepEgg = new OmenSheepEgg(this.randomBehaviour);
        location.addItem(omenSheepEgg);
        return actor + " laid an Omen Sheep egg.";
    }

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

