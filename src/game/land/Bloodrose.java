package game.land;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.item.Seed;

/**
 * A dangerous ground type that damages actors in adjacent locations.
 * Each turn, it deals damage to any actor standing next to it.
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
     * @param location the location of this Bloodrose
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

    public static Seed createBloodroseSeed() {
        return new Seed("Bloodrose Seed", '*', new Bloodrose(), 75, 5);
    }
}
