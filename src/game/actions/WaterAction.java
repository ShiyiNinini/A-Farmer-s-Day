package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.plants.Waterable;

/**
 * An action that allows an actor to water a tree using a watering can.
 * Uses FarmingManager for centralized watering logic.
 * This action delegates the actual watering logic to the {@link Waterable} interface,
 * which is typically implemented by waterable plants or trees. Watering may progress
 * the growth or fruit-bearing state of the plant.
 *
 * @author Shyi Ni
 */
public class WaterAction extends Action {

    private Waterable waterable;

    /**
     * Constructs a WaterAction for the specified waterable entity.
     *
     * @param waterable The plant or tree to be watered
     * @param location The location of the waterable entity (unused in this implementation)
     */
    public WaterAction(Waterable waterable, Location location) {
        this.waterable = waterable;
    }

    /**
     * Executes the water action, watering the waterable entity.
     *
     * @param actor The actor performing the action
     * @param map The game map where the action occurs
     * @return A string describing the result of the watering action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return waterable.water(actor);
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " waters the " + waterable;
    }
}