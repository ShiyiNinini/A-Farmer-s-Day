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
import game.lands.LandStatus;

/**
 * A special creature in the game that has the ability to extend its existence time.
 * When activated with a talisman, it can reduce its game time counter.
 */
public class SpiritGoats extends NPC implements RecoverAbility, ProduceAbility {
    protected GameTime gameTime;
    /**
     * Constructor for SpiritGoats.
     * Initializes the goat with a name, display character, hit points, and recovery ability.
     *
     * @param name        the name of the SpiritGoats
     * @param displayChar the character that will represent the SpiritGoats in the display
     * @param hitPoints   the SpiritGoats's starting hit points
     */
    public SpiritGoats(String name, char displayChar, int hitPoints, int gameTime,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.behaviours.add(new WanderBehaviour());
        this.gameTime  = new GameTime(gameTime);
    }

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

    @Override
    public String canProduction(Actor actor, Location location) {
        if (this.offSpring(actor, location)){
            for (Exit exit: location.getExits()){
                Location nextLocation = exit.getDestination();
                if(!nextLocation.containsAnActor() && !nextLocation.getGround().hasCapability(LandStatus.WALL)){
                    //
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
     * When activated, it reduces its game time counter by 1.
     *
     * @param actor the actor who activated the recovery ability
     * @param map   the game map where the action is taking place
     * @return a string describing the result of the action
     */
    @Override
    public String recover(Actor actor, GameMap map) {
        gameTime.resetGameTime(-1);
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
