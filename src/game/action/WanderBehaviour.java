package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.Random;

/**
 * @author Riordan D. Alfredo
 *
 */
public class WanderBehaviour implements Behaviour {

    /**
     * Random number generator used to pick a random action.
     */
    private final Random random = new Random();

    /**
     * Determines the next action for the actor, which involves moving to a random location on the map.
     * The actor will randomly choose a location they can enter, excluding their current location.
     *
     * @param actor the actor performing the action
     * @param map the current game map
     * @return the randomly chosen action to move to a valid location, or null if no valid action is available
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        ArrayList<Action> actions = new ArrayList<>();

        // Iterate over all locations on the map
        for (int x : map.getXRange()) {
            for (int y : map.getYRange()) {
                Location destination = map.at(x, y);
                // Check if the actor can enter the location and it's not the current location
                if (destination.canActorEnter(actor) && !destination.equals(map.locationOf(actor))) {
                    actions.add(destination.getMoveAction(actor, "randomly", "X"));
                }
            }
        }

        // Return a random move action if available
        if (!actions.isEmpty()) {
            return actions.get(random.nextInt(actions.size()));
        } else {
            return null;
        }
    }
}



