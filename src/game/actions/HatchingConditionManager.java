package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.items.Egg;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * A class that manages hatching conditions for eggs in the game.
 * <p>
 * This class handles different hatching conditions based on environment, time, or other factors.
 * Eggs can register different hatching behaviors for different conditions, and the manager
 * will check all applicable conditions when determining if an egg should hatch.
 * </p>
 *
 * @author Yang Derun
 */
public class HatchingConditionManager implements HatchingCondition {

    /**
     * Stores environment-based spawners, mapped by ground status type.
     */
    private final Map<Status, Consumer<Location>> environmentSpawners = new HashMap<>();

    /**
     * Stores time-based spawners, mapped by required turns.
     */
    private final Map<Integer, Consumer<Location>> timeBasedSpawners = new HashMap<>();

    /**
     * Counter for tracking how many turns the egg has been on the ground.
     */
    private int turnCount = 0;

    /**
     * Adds an environment-based spawner for a specific ground type.
     *
     * @param groundType the status capability that the ground must have
     * @param spawner the creature spawner to use when this condition is met
     */
    public void addEnvironmentCondition(Status groundType, Consumer<Location> spawner) {
        environmentSpawners.put(groundType, spawner);
    }

    /**
     * Adds a time-based spawner that activates after a specific number of turns.
     *
     * @param turnsRequired the number of turns after which the egg should hatch
     * @param spawner the creature spawner to use when this condition is met
     */
    public void addTimeCondition(int turnsRequired, Consumer<Location> spawner) {
        timeBasedSpawners.put(turnsRequired, spawner);
    }

    /**
     * Checks if the egg can hatch based on any of the registered conditions.
     * <p>
     * First checks if the egg is held by a farmer (which prevents hatching).
     * Then increments the turn counter and checks all registered conditions.
     * </p>
     *
     * @param currentLocation the current location of the egg
     * @param egg the egg item being monitored
     * @return true if any hatching condition is met, false otherwise
     */
    @Override
    public boolean canHatch(Location currentLocation, Egg egg) {
        // Prevent hatching if the egg is picked up by a Farmer
        if (isPickedUpByFarmer(currentLocation)) {
            return false;
        }

        // Increment turn counter for time-based conditions
        turnCount++;

        // Check environment-based conditions
        for (Status groundType : environmentSpawners.keySet()) {
            if (checkGroundTypeInSurroundings(currentLocation, groundType)) {
                return true;
            }
        }

        // Check time-based conditions
        for (Integer requiredTurns : timeBasedSpawners.keySet()) {
            if (turnCount >= requiredTurns && !currentLocation.containsAnActor()) {
                return true;
            }
        }

        return false;
    }

    /**
     * Hatches the egg based on the first matching condition.
     * <p>
     * First checks environment-based conditions, then time-based conditions.
     * Uses the appropriate spawner to create the creature.
     * </p>
     *
     * @param currentLocation the current location of the egg
     * @param egg the egg that is hatching
     */
    @Override
    public void hatch(Location currentLocation, Egg egg,boolean randomBehaviour) {
        // First try environment-based hatching
        for (Map.Entry<Status, Consumer<Location>> entry : environmentSpawners.entrySet()) {
            Status groundType = entry.getKey();
            Location hatchLocation = findGroundTypeLocation(currentLocation, groundType);

            if (hatchLocation != null) {
                entry.getValue().accept(hatchLocation);
                currentLocation.removeItem(egg);
                return;
            }
        }

        // Then try time-based hatching
        for (Map.Entry<Integer, Consumer<Location>> entry : timeBasedSpawners.entrySet()) {
            Integer requiredTurns = entry.getKey();

            if (turnCount >= requiredTurns && !currentLocation.containsAnActor()) {
                entry.getValue().accept(currentLocation);
                currentLocation.removeItem(egg);
                return;
            }
        }
    }

    /**
     * Resets the turn counter for time-based conditions.
     * This should be called when the egg is picked up or moved.
     */
    public void resetTurnCount() {
        this.turnCount = 0;
    }

    /**
     * Returns the current turn count.
     *
     * @return the number of turns the egg has been on the ground
     */
    public int getTurnCount() {
        return turnCount;
    }

    /**
     * Checks if any surrounding location has the specified ground type and is unoccupied.
     *
     * @param currentLocation the current location of the egg
     * @param groundType the ground type to check for
     * @return true if a suitable location is found, false otherwise
     */
    private boolean checkGroundTypeInSurroundings(Location currentLocation, Status groundType) {
        for (Exit exit : currentLocation.getExits()) {
            Location surrounding = exit.getDestination();

            if (surrounding.getGround().hasCapability(groundType) && !surrounding.containsAnActor()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Finds the first surrounding location with the specified ground type that is unoccupied.
     *
     * @param currentLocation the current location of the egg
     * @param groundType the ground type to find
     * @return the first suitable surrounding location, or null if none found
     */
    private Location findGroundTypeLocation(Location currentLocation, Status groundType) {
        for (Exit exit : currentLocation.getExits()) {
            Location surrounding = exit.getDestination();

            if (surrounding.getGround().hasCapability(groundType) && !surrounding.containsAnActor()) {
                return surrounding;
            }
        }
        return null;
    }
}