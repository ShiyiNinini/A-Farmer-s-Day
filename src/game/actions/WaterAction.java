package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Plants.FruitTree;
import game.Plants.Waterable;

/**
 * An action that allows an actor to water a tree using a watering can.
 * Uses FarmingManager for centralized watering logic.
 *
 * @author Assistant
 */
public class WaterAction extends Action {

    private Waterable waterable;

    public WaterAction(Waterable waterable, Location location) {
        this.waterable = waterable;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return waterable.water(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " waters the " + waterable;
    }
}