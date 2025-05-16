package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.Ability;
import game.action.RecoverAbility;
import game.action.RecoverAction;


/**
 * A class representing a Talisman that an actor can pick up and drop
 * @author Adrian Kristanto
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

