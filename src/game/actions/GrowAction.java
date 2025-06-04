package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An action that allows an actor to use a growth ability on a target.
 * This action represents the use of growth capabilities on entities that can grow.
 *
 * @author [Your Name]
 */
public class GrowAction extends Action {
    private GrowAbility growAbility;

    /**
     * Constructor for GrowAction.
     *
     * @param growAbility the entity with growth ability that will be used
     */
    public GrowAction(GrowAbility growAbility) {
        this.growAbility = growAbility;
    }

    /**
     * Executes the growth action.
     * Delegates the actual growth logic to the target's grow method.
     *
     * @param actor the actor performing the growth action
     * @param map the game map where the action is being performed
     * @return a string describing the result of the growth action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return growAbility.canGrow(actor, map);
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " uses growth ability on " + growAbility;
    }
}