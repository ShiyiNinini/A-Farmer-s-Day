package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A seed that can be planted to grow a Bloodrose.
 * Planting this seed requires stamina and causes damage to the planter.
 */
public class BloodroseSeed extends Seed {

    /**
     * Constructor for BloodroseSeed.
     * Initializes the seed with a name, display character, and portability.
     */
    public BloodroseSeed() {
        super("Bloodrose Seed", '*', true);
    }

    /**
     * Plants the Bloodrose seed at the specified location.
     * The planter takes damage and loses stamina in the process.
     *
     * @param location the location where the seed will be planted
     * @param actor the actor planting the seed
     */
    @Override
    public void plant(Location location, Actor actor) {
        actor.hurt(5);
        location.setGround(new Bloodrose());
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 75);
    }
}