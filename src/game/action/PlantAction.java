package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.land.LandStatus;

/**
 * An action that allows an actor to plant a seed in the game.
 * This action can only be performed on soil ground and requires the actor to have the seed in their inventory.
 *
 * @author Yang Derun
 */
public class PlantAction extends Action {
    private Plantable seed;

    /**
     * Constructor for PlantBloom action.
     *
     * @param seed the seed item to be planted
     */
    public PlantAction(Plantable seed) {
        this.seed = seed;
    }

    /**
     * Executes the planting action.
     * Checks if the ground is suitable for planting (must be soil) and plants the seed if possible.
     *
     * @param actor the actor performing the action
     * @param map the game map where the action is being performed
     * @return a string describing the result of the action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        Location location = map.locationOf(actor);
        if (!(location.getGround().hasCapability(LandStatus.SOIL))) {
            return actor + " cannot plant here. Seeds can only be planted on soil.";
        }
//        actor.removeItemFromInventory(this);
        seed.plant(location, actor);
        return actor + " planted " + seed;
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor the actor performing the action
     * @return a string describing the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " plants " + seed;
    }
}
