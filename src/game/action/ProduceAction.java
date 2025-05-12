package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public class ProduceAction extends Action {
    private ProduceAbility produceAbility;

    public ProduceAction(ProduceAbility produceAbility) {
        this.produceAbility = produceAbility;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return produceAbility.canProduction(actor, map.locationOf(actor));
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " produces offspring";
    }

}
