package game.creature;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.GameTime;
import game.action.RecoverAbility;
import game.actors.BeAttackedNPC;
import game.weapon.BareFist;

/**
 * A special creature in the game that has the ability to extend its existence time.
 * When activated with a talisman, it can reduce its game time counter.
 */
public class SpiritGoats extends BeAttackedNPC implements RecoverAbility {
    protected GameTime gameTime;
    /**
     * Constructor for SpiritGoats.
     * Initializes the goat with a name, display character, hit points, and recovery ability.
     *
     * @param name        the name of the SpiritGoats
     * @param displayChar the character that will represent the SpiritGoats in the display
     * @param hitPoints   the SpiritGoats's starting hit points
     */
    public SpiritGoats(String name, char displayChar, int hitPoints, int gameTime) {
        super(name, displayChar, hitPoints);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.gameTime  = new GameTime(gameTime);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        if (gameTime.turnTimer(this, map)){
            return new DoNothingAction();
        }
        return super.playTurn(actions, lastAction, map, display);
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
}
