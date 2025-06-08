package game.lands;

import edu.monash.fit2099.engine.positions.Ground;
import game.actors.Status;

/**
 * A class representing the soil in the valley
 * @author Adrian Kristanto
 */
public class Soil extends Ground {

    /**
     * Constructor for Soil.
     * Initializes the ground with a display character '.' and name "Soil".
     * Adds the SOIL capability.
     */
    public Soil() {
        super('.', "Soil");
        this.addCapability(Status.PLANTABLE);
    }
}
