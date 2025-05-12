package game.creature;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.action.Ability;
import game.action.GameTime;
import game.action.RecoverAbility;
import game.actors.BeAttackedNPC;
import game.item.Inheritree;
import game.land.LandStatus;

/**
 * A special creature in the game that has the ability to transform surrounding ground into Inheritree.
 * When activated with a talisman, it can create Inheritree on adjacent non-wall and non-floor locations.
 */
public class OmenSheep extends BeAttackedNPC implements RecoverAbility {
    protected GameTime gameTime;
    /**
     * Constructor for OmenSheep.
     * Initializes the sheep with a name, display character, hit points, and recovery ability.
     *
     * @param name        the name of the OmenSheep
     * @param displayChar the character that will represent the OmenSheep in the display
     * @param hitPoints   the OmenSheep's starting hit points
     */
    public OmenSheep(String name, char displayChar, int hitPoints, int gameTime) {
        super(name, displayChar, hitPoints);
        this.addCapability(Ability.RECOVER_ABILITY);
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
        return super.playTurn(actions, lastAction, map, display);
    }
}

