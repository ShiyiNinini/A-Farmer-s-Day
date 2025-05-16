package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Ability;


/**
 * A class representing a Talisman that an actor can pick up and drop
 * Created by:
 * @author Adrian Kristanto
 * Modify by:
 * @author Yang Derun
 */
public class Talisman extends Item{

    /**
     * Constructor for Talisman.
     * Initializes the talisman with a name, display character, and portability.
     */
    public Talisman() {
        super("Talisman", 'o', true);
    }

    @Override
    public void tick(Location currentLocation, Actor actor) {
        actor.addCapability(Ability.RECOVER_ABILITY);
    }
}

