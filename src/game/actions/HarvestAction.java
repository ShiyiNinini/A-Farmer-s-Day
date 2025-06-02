package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Plants.FruitTree;
import game.Plants.FarmingManager;

/**
 * An action that allows an actor to harvest fruit from a tree.
 * Uses FarmingManager for centralized harvesting logic.
 *
 * @author Assistant
 */
public class HarvestAction extends Action {

    private FruitTree tree;
    private boolean isChoppingWithAxe;

    public HarvestAction(FruitTree tree, boolean isChoppingWithAxe) {
        this.tree = tree;
        this.isChoppingWithAxe = isChoppingWithAxe;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return tree.harvest(actor, map);
    }

    @Override
    public String menuDescription(Actor actor) {
        if (isChoppingWithAxe) {
            return actor + " chops down the " + tree + " with an axe";
        } else {
            return actor + " chops down the " + tree + " and gets its fruit";
        }
    }
}