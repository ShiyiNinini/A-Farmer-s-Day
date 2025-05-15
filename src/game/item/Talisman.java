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

    /**
     * Returns a list of actions that can be performed with this talisman.
     * Adds recovery actions for any recoverable entities in the current location or adjacent locations.
     *
     * @param owner the actor who owns this talisman
     * @param map the game map
     * @return a list of actions that can be performed
     */
//    @Override
//    public ActionList allowableActions(Actor owner, GameMap map) {
//
//        ActionList actions = new ActionList();
//        actions.add();
//        Location location = map.locationOf(owner);
//
//        if (location.getGround().hasCapability(Ability.RECOVER_ABILITY)) {
//            RecoverAbility recoverAbility = (RecoverAbility) location.getGround();
//            actions.add(new RecoverAction(recoverAbility, location));
//        }
//
//        for (Exit exit : location.getExits()) {
//            Location nextLocation = exit.getDestination();
//            if (nextLocation.containsAnActor() && nextLocation.getActor().hasCapability(Ability.RECOVER_ABILITY)) {
//                RecoverAbility recoverAbility = (RecoverAbility) nextLocation.getActor();
//                actions.add(new RecoverAction(recoverAbility, nextLocation));
//            }
//        }
//
//        return actions;

}

