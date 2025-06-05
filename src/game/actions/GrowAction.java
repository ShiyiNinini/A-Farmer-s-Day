package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An action that allows an actor to execute growth abilities.
 * This action serves as a wrapper around entities that implement the GrowAbility interface,
 * providing a standardized way to trigger growth behaviors within the game's action system.
 *
 * The GrowAction is typically used by:
 * - Boss creatures that need to grow stronger when no enemies are nearby
 * - Plant-like entities that expand over time
 * - Any actor that has developmental or enhancement capabilities
 *
 * This action delegates the actual growth logic to the target entity's canGrow method,
 * allowing for flexible and varied growth implementations while maintaining consistency
 * in the action execution framework.
 *
 * Usage flow:
 * 1. Create GrowAction with a GrowAbility implementer
 * 2. Execute the action to trigger growth
 * 3. Growth effects are applied by the target entity
 * 4. Results are returned as descriptive text
 *
 * @author Yang Derun
 * @see GrowAbility
 * @see Action
 */
public class GrowAction extends Action {

    /**
     * The entity that possesses growth abilities and will perform the growth when executed
     */
    private GrowAbility growAbility;

    /**
     * Constructor for GrowAction.
     * Creates a new growth action that will trigger the growth behavior
     * of the specified GrowAbility implementer when executed.
     *
     * @param growAbility the entity with growth ability that will be used for the growth action
     */
    public GrowAction(GrowAbility growAbility) {
        this.growAbility = growAbility;
    }

    /**
     * Executes the growth action by delegating to the target's growth method.
     * This method triggers the actual growth behavior defined by the GrowAbility
     * implementer, allowing the entity to perform its specific growth mechanics.
     *
     * The execution process:
     * 1. Calls the canGrow method on the stored GrowAbility
     * 2. Passes the executing actor and current map as context
     * 3. Returns the result string describing what occurred during growth
     *
     * @param actor the actor performing the growth action (typically the same as the growAbility)
     * @param map   the game map where the action is being performed
     * @return a string describing the result of the growth action, including any
     *         effects applied, healing performed, or components created
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return growAbility.canGrow(actor, map);
    }

    /**
     * Returns a description of this action for display in the menu system.
     * This method provides user-friendly text that describes what the action will do
     * when selected, helping players understand the available actions.
     *
     * @param actor the actor who would perform the action
     * @return a string describing the action in a user-friendly format
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " uses growth ability on " + growAbility;
    }
}