package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Plants.FruitTree;
import game.Plants.FarmingManager;

/**
 * An action that allows an actor to water a tree using a watering can.
 * Uses FarmingManager for centralized watering logic.
 *
 * @author Assistant
 */
public class WaterAction extends Action {

    private FruitTree tree;
    private Location location;

    public WaterAction(FruitTree tree, Location location) {
        this.tree = tree;
        this.location = location;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        String result = tree.water(actor, map);

        FarmingManager manager = new FarmingManager();
        String tip = manager.getFarmingTip(tree);

        return result + " " + tip;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " waters the " + location.getGround().toString() +
                " (" + tree.getWaterCount() + "/" + tree.getRequiredWaterCount() + " waterings)";
    }
}