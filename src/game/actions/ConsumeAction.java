package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An action that allows an actor to consume something in the game.
 * This action is used to implement the consumption behavior defined by ConsumeAbility.
 *
 * @author Yang Derun
 */
public class ConsumeAction extends Action {
    private ConsumeAbility consumeAbility;

    /**
     * Constructor for ConsumeAction.
     *
     * @param consumeAbility The ability that defines how consumption works
     */
    public ConsumeAction(ConsumeAbility consumeAbility) {
        this.consumeAbility = consumeAbility;
    }

    /**
     * Executes the consumption action.
     *
     * @param actor The actor performing the action
     * @param map The game map where the action is being performed
     * @return A string describing the result of the consumption
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return consumeAbility.canConsume(actor, map.locationOf(actor));
    }

    /**
     * Returns a description of this action for the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " consume " + consumeAbility;
    }
}
