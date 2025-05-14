package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.land.LandStatus;
import game.land.Soil;

/**
 * A beneficial ground type that heals actors in adjacent locations and purifies blighted ground.
 * Each turn, it heals adjacent actors and converts blighted ground to soil.
 */
public class Inheritree extends Ground {

    /**
     * Constructor for Inheritree.
     * Initializes the ground with a display character 't' and name "Inheritree".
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
     * @param location the location of this Inheritree
     */
    @Override
    public void tick(Location location){
        for (Exit exit : location.getExits()){
            Location adjacentLocation = exit.getDestination();

            if (adjacentLocation.containsAnActor()){
                Actor actor = adjacentLocation.getActor();
                actor.heal(5);
                if (actor.hasAttribute(BaseActorAttributes.STAMINA)){
                    actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 5);
                }
            }

            if(adjacentLocation.getGround().hasCapability(LandStatus.BLIGHT)){
                adjacentLocation.setGround(new Soil());
            }
        }
    }

    public static Seed createInheritreeSeed() {
        return new Seed("Inheritree Seed", '*', new Inheritree(), 25, 0);
    }

//    private class InheritreeSeed extends Seed {
//        public InheritreeSeed() {
//            super("Inheritree Seed", '*');
//        }
//
//        @Override
//        public void plant(Location location, Actor actor) {
//            location.setGround(new Inheritree());
//            actor.modifyAttribute(BaseActorAttributes.STAMINA,
//                    ActorAttributeOperations.DECREASE, 25);
//        }
//    }
//

}
