package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class ConsumeAction extends Action {
    private ConsumeAbility consumeAbility;

    public ConsumeAction(ConsumeAbility consumeAbility) {
        this.consumeAbility = consumeAbility;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return consumeAbility.canConsume(actor, map.locationOf(actor));
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " consume " + consumeAbility;
    }
}
