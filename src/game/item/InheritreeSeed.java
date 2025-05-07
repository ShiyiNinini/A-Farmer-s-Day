package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A seed that can be planted to grow an Inheritree.
 * Planting this seed requires stamina from the planter.
 */
public class InheritreeSeed extends Seed {
    /**
     * Constructor for InheritreeSeed.
     * Initializes the seed with a name, display character, and portability.
     */
    public InheritreeSeed() {
        super("Inheritree Seed", '*', true);
    }

    /**
     * Plants the Inheritree seed at the specified location.
     * The planter loses stamina in the process.
     *
     * @param location the location where the seed will be planted
     * @param actor the actor planting the seed
     */
    @Override
    public void plant(Location location, Actor actor) {
        location.setGround(new Inheritree());
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 25);
    }
}
