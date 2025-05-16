package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface that represents entities with the ability to recover or heal.
 * Classes implementing this interface can perform recovery actions on actors.
 *
 * @author Yang Derun
 */
public interface RecoverAbility {

    /**
     * Performs a recovery action on the specified actor.
     *
     * @param actor the actor to be recovered
     * @param map the game map where the recovery is taking place
     * @return a string describing the result of the recovery action
     */
    String recover(Actor actor, GameMap map);
}
