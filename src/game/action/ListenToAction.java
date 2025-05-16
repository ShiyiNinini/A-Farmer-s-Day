package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Speakable;

/**
 * An Action that allows an actor to listen to another actor's monologue.
 * This action can only be performed on actors that have the SPEAK_ABILITY capability
 * and implement the Speakable interface.
 * 
 * When executed, this action will retrieve a random monologue from the target actor,
 * which may be context-sensitive based on the current game state.
 * 
 * @author Wanyue Li
 * @see Action
 * @see Speakable
 * @see Ability#SPEAK_ABILITY
 */
public class ListenToAction extends Action {
    /**
     * The actor that will be listened to.
     */
    private Speakable speakable;
//    private Actor target;

//    /**
//     * Constructor for ListenToAction.
//     * Creates a new action to listen to the specified target actor.
//     *
//     * @param target the actor whose monologue will be listened to
//     */
//
//    public ListenToAction(Actor target) {
//        this.target = target;
//    }


    public ListenToAction(Speakable speakable) {
        this.speakable = speakable;
    }

    /**
     * Executes the listen action.
     * If the target has the SPEAK_ABILITY capability, retrieves and returns
     * a random monologue from them. Otherwise, returns a failure message.
     *
     * @param actor the actor performing the listening action
     * @param map   the game map where the action is being performed
     * @return the monologue spoken by the target, or a failure message if the target cannot speak
     */
    @Override
    public String execute(Actor actor, GameMap map) {
//        if (target.hasCapability(Ability.SPEAK_ABILITY)) {
//            return ((Speakable)target).getRandomMonologue(actor, map);
//        }
        return speakable.getRandomMonologue(actor, map);
    }

    /**
     * Returns a description of this action suitable for displaying in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the listen action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + speakable;
    }
}
