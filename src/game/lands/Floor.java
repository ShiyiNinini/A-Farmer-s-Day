package game.lands;

import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class that represents the floor inside a building.
 * @author Riordan D. Alfredo
 */
public class Floor extends Ground {

    /**
     * Constructor for Floor.
     * Initializes the ground with a display character '_' and name "Floor".
     * Adds the FLOOR capability.
     */
    public Floor() {
        super('_', "Floor");
        this.addCapability(LandStatus.FLOOR);
    }
}
