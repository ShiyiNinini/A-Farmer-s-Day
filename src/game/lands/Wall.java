package game.lands;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import game.actors.Status;

/**
 * A class representing a wall that cannot be entered by any actor
 * @author Riordan D. Alfredo
 */
public class Wall extends Ground {

    /**
     * Constructor for Wall.
     * Initializes the ground with a display character '#' and name "Wall".
     * Adds the WALL capability.
     */
    public Wall() {
        super('#', "Wall");
        this.addCapability(Status.BLOCKER);
    }

    /**
     * Determines if an actor can enter this ground type.
     * For walls, this always returns false as no actor can enter a wall.
     *
     * @param actor the actor attempting to enter
     * @return false, as walls are impassable
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
