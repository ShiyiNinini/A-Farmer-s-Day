package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Speakable;

public class ListenToAction extends Action {
    private Actor target;

    public ListenToAction(Actor target) {
        this.target = target;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (target.hasCapability(Ability.SPEAK_ABILITY)) {
            return ((Speakable)target).getRandomMonologue(actor, map); // Hard code
        }
        return actor + " cannot listen to " + target;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " listens to " + target;
    }
}
