package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Egg;
/**
 * {@code HatchingCondition} is an interface defining the hatching behavior for an {@link Egg}.
 * <p>
 * Different egg types can implement their own hatching conditions, such as:
 * <ul>
 *     <li>Hatching near specific ground types (e.g., CURSED_ENTITIES or GRACE_ENTITIES) with no actor present.</li>
 *     <li>Hatching after a certain number of turns.</li>
 *     <li>Hatching under other environmental conditions.</li>
 * </ul>
 * </p>
 *
 * Created by:
 * @author Najah Zumana
 * Modified by:
 * @author Yang Derun
 */

public interface HatchingCondition {

    /**
     * Called every game tick to determine if the egg should hatch according to its conditions.
     * <p>
     * Each implementation will define specific conditions for hatching.
     * </p>
     *
     * @param currentLocation the current location of the egg
     * @param egg the egg item being monitored
     * @return true if the egg should hatch, false otherwise
     */
    boolean canHatch(Location currentLocation, Egg egg);

    /**
     * Performs the hatching process when conditions are met.
     * <p>
     * Implementations should create the appropriate creature and place it in the correct location.
     * </p>
     *
     * @param currentLocation the current location of the egg
     * @param egg the egg that is hatching
     */
    void hatch(Location currentLocation, Egg egg,boolean randomBehaviour);

    /**
     * Utility method to check if the egg's current location has a farmer.
     *
     * @param currentLocation the current location of the egg
     * @return true if a farmer is present at the location, false otherwise
     */
    default boolean isPickedUpByFarmer(Location currentLocation) {
        Actor actor = currentLocation.getActor();
        return actor != null && actor.hasCapability(game.actors.Status.FARMER);
    }

    /**
     * Utility method to check if a location is occupied by an actor.
     *
     * @param location the location to check
     * @return true if the location contains an actor, false otherwise
     */
    default boolean isLocationOccupied(Location location) {
        return location.containsAnActor();
    }
}