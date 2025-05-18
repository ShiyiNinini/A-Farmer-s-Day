package game.lands;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.items.Seed;

/**
 * A beneficial ground type that heals actors in adjacent locations and purifies blighted ground.
 * Each turn, it heals adjacent actors by 5 hit points and restores 5 stamina points if they have it.
 * It also converts any adjacent blighted ground to soil.
 * Inheritree can be planted using its seed.
 *
 * Created by:
 * @author Yang Derun
 * Modify by:
 * @author Li Wanyue
 */
public class Inheritree extends Ground {

    /**
     * Constructor for Inheritree.
     * Initializes the ground with a display character 't' and name "Inheritree".
     * Adds the GRACE_ENTITIES capability.
     */
    public Inheritree() {
        super('t', "Inheritree");
        this.addCapability(Status.GRACE_ENTITIES);
    }

    /**
     * Performs the Inheritree's effect each turn.
     * Heals adjacent actors by 5 hit points and restores 5 stamina if they have it.
     * Also converts any adjacent blighted ground to soil.
     *
     * @param location The location of this Inheritree
     */
    @Override
    public void tick(Location location){
        for (Exit exit : location.getExits()){
            Location adjacentLocation = exit.getDestination();

            if (adjacentLocation.containsAnActor()){
                Actor actor = adjacentLocation.getActor();
                if (actor.getAttribute(BaseActorAttributes.HEALTH) > 0){
                    actor.heal(5);
                    if (actor.hasAttribute(BaseActorAttributes.STAMINA)){
                        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 5);
                    }
                }
            }

            if(adjacentLocation.getGround().hasCapability(LandStatus.BLIGHT)){
                adjacentLocation.setGround(new Soil());
            }
        }
    }

    /**
     * Creates a new Inheritree seed.
     * The seed can be used to plant a new Inheritree.
     *
     * @return A new Seed object representing an Inheritree seed
     */
    public static Seed createInheritreeSeed() {
        return new Seed("Inheritree Seed", '*', new Inheritree(), 25, 0);
    }
}
