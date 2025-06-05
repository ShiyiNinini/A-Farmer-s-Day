package game.plants;

import edu.monash.fit2099.engine.actors.Actor;

/**
 * An interface representing entities that can be watered in the game.
 * Classes implementing this interface support watering actions, which may
 * affect their state (e.g., growth, fruit production). The interface provides
 * methods to perform the watering action and to query how many waterings are required
 * for a significant change (such as bearing fruit).
 *
 * @author Shiyi Ni
 */
public interface Waterable {

    /**
     * Waters this object, potentially changing its state
     *
     * @param actor the actor performing the watering action
     * @return a string describing the result of the watering action
     */
    String water(Actor actor);

    /**
     * Returns the number of waterings required for this object to reach a significant state
     *
     * @return the required number of waterings
     */
    int getRequiredWaterCount();
}
