package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An action that allows an actor to produce offspring in the game.
 * This action is used to implement the production behavior defined by ProduceAbility.
 *
 * @author Yang Derun
 */
public class ProduceAction extends Action {
    private ProduceAbility produceAbility;

    /**
     * Constructor for ProduceAction.
     *
     * @param produceAbility The ability that defines how production works
     */
    public ProduceAction(ProduceAbility produceAbility) {
        this.produceAbility = produceAbility;
    }

    /**
     * Executes the production action.
     *
     * @param actor The actor performing the action
     * @param map The game map where the action is being performed
     * @return A string describing the result of the production
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return produceAbility.canProduction(actor, map.locationOf(actor));
    }

    /**
     * Returns a description of this action for the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " produces offspring";
    }
}
