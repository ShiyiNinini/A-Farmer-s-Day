package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface that defines the ability to produce offspring in the game.
 * This interface provides methods to check if an actor can produce offspring and
 * what happens when they do.
 *
 * @author Yang Derun
 */
public interface ProduceAbility {
    /**
     * Checks if the actor can produce offspring at the given location.
     *
     * @param actor The actor attempting to produce offspring
     * @param location The location where the production is attempted
     * @return true if the actor can produce offspring, false otherwise
     */
    boolean offSpring(Actor actor, Location location);

    /**
     * Returns a description of what happens when the actor produces offspring.
     *
     * @param actor The actor performing the production
     * @param location The location where the production occurs
     * @return A string describing the production result
     */
    String canProduction(Actor actor, Location location);
}
