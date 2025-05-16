package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An interface that represents items that can be planted in the game.
 * Classes implementing this interface can be planted at specific locations by actors.
 *
 * @author Yang Derun
 */
public interface Plantable {

    /**
     * Plants the item at the specified location.
     *
     * @param location the location where the item will be planted
     * @param actor the actor who is planting the item
     */
    void plant(Location location, Actor actor);
}
