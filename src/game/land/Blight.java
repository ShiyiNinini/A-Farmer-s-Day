package game.land;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.action.Ability;
import game.action.RecoverAbility;
import game.action.RecoverAction;
import game.actors.Status;

/**
 * A class representing a blight covering the ground of the valley.
 * @author Adrian Kristanto
 */
public class Blight extends Ground implements RecoverAbility {

    /**
     * Constructor for Blight.
     * Initializes the ground with a display character 'x' and name "Blight".
     * Adds the BLIGHT and RECOVER_ABILITY capabilities.
     */
    public Blight() {
        super('x', "Blight");
        this.addCapability(LandStatus.BLIGHT);
        this.addCapability(Ability.RECOVER_ABILITY);
        this.addCapability(Status.CURSED_ENTITIES);
    }
    /**
     * Implements the recovery ability of the Blight.
     * When activated with a talisman, it transforms the blighted ground into soil.
     *
     * @param actor the actor who activated the recovery ability
     * @param map   the game map where the action is taking place
     * @return a string describing the result of the action
     */
    @Override
    public String recover(Actor actor, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        actorLocation.setGround(new Soil());
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 50);
        return actor + " used Talisman to cure the blight and turn it into soil";
    }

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
