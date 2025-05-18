package game.lands;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Ability;
import game.actions.RecoverAbility;
import game.actions.RecoverAction;
import game.actors.Status;

/**
 * A class representing a blight covering the ground of the valley.
 * Blight is a cursed ground type that can be cured using a talisman.
 * When cured, it transforms into soil and consumes stamina from the actor.
 *
 * Created by:
 * @author Adrian Kristanto
 * Modify by:
 * @author Yang Derun
 */
public class Blight extends Ground implements RecoverAbility {

    /**
     * Constructor for Blight.
     * Initializes the ground with a display character 'x' and name "Blight".
     * Adds the BLIGHT, RECOVER_ABILITY, and CURSED_ENTITIES capabilities.
     */
    public Blight() {
        super('x', "Blight");
        this.addCapability(LandStatus.BLIGHT);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.addCapability(Status.CURSED_ENTITIES);
    }

    /**
     * Implements the recovery ability of the Blight.
     * When activated with a talisman, it transforms the blighted ground into soil
     * and decreases the actor's stamina by 50 points.
     *
     * @param actor The actor who activated the recovery ability
     * @param map The game map where the action is taking place
     * @return A string describing the result of the action
     */
    @Override
    public String recover(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        actorLocation.setGround(new Soil());
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 50);
        return actor + " used Talisman to cure the blight and turn it into soil";
    }

    /**
     * Returns a list of allowable actions for an actor at this location.
     * If the actor has the RECOVER_ABILITY capability and is at this location,
     * adds a RecoverAction to the list of possible actions.
     *
     * @param actor The actor at this location
     * @param location The location of this ground
     * @param direction The direction of this ground relative to the actor
     * @return A list of allowable actions
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        if(actor.hasCapability(Ability.RECOVER_ABILITY) && location.containsAnActor() && location.getActor() == actor){
            ActionList actions = new ActionList();
            actions.add(new RecoverAction(this));
            return actions;
        }
        return super.allowableActions(actor, location, direction);
    }
}
