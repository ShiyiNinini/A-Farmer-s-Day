package game.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


/**
 * An interface representing entities that can be picked or harvested in the game.
 * Classes implementing this interface support harvesting actions, which may
 * yield items or resources and typically consume stamina from the actor.
 *
 * @author Shiyi Ni
 */
public interface Pickable {

    /**
     * Performs the crop (harvest or chop) action on this object.
     *
     * @param actor the actor performing the crop action
     * @param map the game map where the action occurs
     * @return a string describing the result of the crop action
     */
    String crop(Actor actor, GameMap map);

    /**
     * Returns the stamina cost required to harvest or chop this object.
     *
     * @return the stamina cost for harvesting or chopping
     */
    int getHarvestStaminaCost();
}
