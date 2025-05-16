package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface that defines the ability to consume items or objects in the game.
 * This interface provides methods to check if an actor can consume something and
 * what happens when they do.
 *
 * @author Yang Derun
 */
public interface ConsumeAbility {
    /**
     * Checks if the actor can consume something at the given location.
     *
     * @param actor The actor attempting to consume
     * @param location The location where the consumption is attempted
     * @return true if the actor can consume, false otherwise
     */
    boolean ifConsume(Actor actor, Location location);

    /**
     * Returns a description of what happens when the actor consumes something.
     *
     * @param actor The actor performing the consumption
     * @param location The location where the consumption occurs
     * @return A string describing the consumption result
     */
    String canConsume(Actor actor, Location location);
}
