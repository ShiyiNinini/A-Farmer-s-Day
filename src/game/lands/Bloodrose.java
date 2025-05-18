package game.lands;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.items.Seed;

/**
 * A dangerous ground type that damages actors in adjacent locations.
 * Each turn, it deals 10 damage points to any actor standing next to it.
 * Bloodrose can be planted using its seed.
 *
 * Created by:
 * @author Yang Derun
 * Modify by:
 * @author Li Wanyue
 */
public class Bloodrose extends Ground {

    /**
     * Constructor for Bloodrose.
     * Initializes the ground with a display character 'w' and name "Bloodrose".
     */
    public Bloodrose() {
        super('w', "Bloodrose");
    }

    /**
     * Performs the Bloodrose's effect each turn.
     * Damages any actor in adjacent locations by 10 hit points.
     *
     * @param location The location of this Bloodrose
     */
    @Override
    public void tick(Location location) {
        for (Exit exit : location.getExits()) {
            Location adjacentLocation = exit.getDestination();

            if (adjacentLocation.containsAnActor()) {
                Actor actor = adjacentLocation.getActor();
                actor.hurt(10);
            }
        }
    }

    /**
     * Creates a new Bloodrose seed.
     * The seed can be used to plant a new Bloodrose.
     *
     * @return A new Seed object representing a Bloodrose seed
     */
    public static Seed createBloodroseSeed() {
        return new Seed("Bloodrose Seed", '*', new Bloodrose(), 75, 5);
    }
}
