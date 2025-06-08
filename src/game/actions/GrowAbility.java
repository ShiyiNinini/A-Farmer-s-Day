package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface for entities that have the ability to grow or develop additional capabilities.
 * This interface defines the contract for growth behavior in the game system,
 * allowing various entities (such as boss creatures) to implement their own
 * specific growth mechanics.
 *
 * Growth abilities typically involve:
 * - Enhancing the entity's power or capabilities
 * - Adding new components or parts to the entity
 * - Healing or restoring the entity
 * - Creating sub-entities or spawning additional elements
 *
 * Implementers of this interface should define the specific growth behavior
 * appropriate for their entity type. The growth process may vary significantly
 * between different types of growable entities.
 *
 * Common implementations include:
 * - Boss creatures that develop branches and leaves
 * - Plants that can spread or increase in size
 * - Structures that can expand or upgrade themselves
 *
 * @author Yang Derun
 * @see GrowAction
 */
public interface GrowAbility {

    /**
     * Executes the growth behavior for this entity.
     * This method defines how the entity grows, what changes occur,
     * and what effects are applied as a result of the growth.
     *
     * The implementation should handle:
     * - Determining if growth is possible under current conditions
     * - Applying the growth effects (healing, component addition, etc.)
     * - Updating the entity's state to reflect the growth
     * - Generating appropriate feedback about the growth results
     *
     * @param actor the actor that is growing (typically the entity implementing this interface)
     * @param map   the game map where the growth is taking place
     * @return a string describing the results of the growth action, including any
     *         effects applied, components created, or changes made to the entity
     */
    String canGrow(Actor actor, GameMap map);
}