package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Interface representing an actor's ability to speak and provide monologues.
 * Any actor that implements this interface can be listened to using the ListenToAction.
 * The actor must also have the SPEAK_ABILITY capability to be able to speak.
 * 
 * Implementing classes should provide context-sensitive monologues that can vary
 * based on the current game state, such as:
 * - The speaker's current condition (health, inventory, etc.)
 * - The listener's status
 * - Environmental conditions
 * 
 * @author Wanyue Li
 * @see game.actions.ListenToAction
 * @see game.actions.Ability#SPEAK_ABILITY
 */
public interface Speakable {
    /**
     * Returns a random monologue appropriate for the current game state.
     * The returned monologue may vary based on various factors such as
     * the speaker's condition, the listener's status, and environmental conditions.
     *
     * @param actor the actor who is listening to the monologue
     * @param map   the game map where the interaction is occurring
     * @return a contextually appropriate monologue string
     */
    String getRandomMonologue(Actor actor, GameMap map);
}
