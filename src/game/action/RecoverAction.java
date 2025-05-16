package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An action that allows an actor to use a recovery ability on a target.
 * This action represents the use of a Talisman for recovery purposes.
 *
 * @author Yang Derun
 */
public class RecoverAction extends Action {

    private RecoverAbility target;

    /**
     * Constructor for RecoverAction.
     *
     * @param target the entity with recovery ability that will be used
     */
    public RecoverAction(RecoverAbility target) {
        this.target = target;
    }

    /**
     * Executes the recovery action.
     * Delegates the actual recovery logic to the target's recover method.
     *
     * @param actor the actor performing the recovery action
     * @param map the game map where the action is being performed
     * @return a string describing the result of the recovery action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return target.recover(actor, map);
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " uses Talisman on " + target;
    }
}
