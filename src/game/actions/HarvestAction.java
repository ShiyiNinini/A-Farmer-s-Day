package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Plants.FruitTree;
import game.Plants.Pickable;

/**
 * An action that allows an actor to harvest fruit from a tree.
 * Uses FarmingManager for centralized harvesting logic.
 *
 * @author Assistant
 */
public class HarvestAction extends Action {

    private Pickable pickable;
    private boolean isChoppingWithAxe;

    public HarvestAction(FruitTree pickable, boolean isChoppingWithAxe) {
        this.pickable = pickable;
        this.isChoppingWithAxe = isChoppingWithAxe;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return pickable.harvest(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        if (isChoppingWithAxe) {
            return actor + " chops down the " + pickable + " with an axe";
        } else {
            return actor + " chops down the " + pickable + " and gets its fruit";
        }
    }
}