package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.HatchConditions;

public class GoldenEgg extends Egg {
    public GoldenEgg() {
        super("Golden Egg", '0', true);
    }

    @Override
    public void tick(Location currentLocation) {
        HatchConditions hatchConditions = new HatchConditions(currentLocation);
        if (hatchConditions.shouldHatch()) {
            hatchConditions.hatch();
            currentLocation.removeItem(this);
        }
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
        return actor + " consumes Golden Egg, stamina increased by 20.";
    }
}

/*

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import game.action.ConsumeAbility;
import game.actors.Status;
import game.creature.GoldenBeetle;
import game.creature.OmenSheep;
import game.creature.SpiritGoats;
import game.item.Egg;

public class GoldenEgg extends Egg implements ConsumeAbility {
    public GoldenEgg() {
        super("Golden Egg", '0', true);  // Same display char '0'
    }

//    @Override
//    protected void hatch(Location currentLocation) {
//        // Hatch into GoldenBeetle if the surrounding tiles have cursed entities
//        for (Exit exit : currentLocation.getExits()) {
//            Location surroundingLocation = exit.getDestination();
//            if (surroundingLocation.getGround().hasCapability(Status.CURSED_ENTITIES)) {
//                GoldenBeetle newBeetle = new GoldenBeetle("Golden Beetle", 'b', 24);
//                surroundingLocation.addActor(newBeetle);
//                currentLocation.removeItem(this);
//                break; // Stop checking after the first cursed entity is found
//            }
//        }
//    }
//
//    @Override
//    protected boolean shouldHatchBasedOnSurroundings(Location currentLocation) {
//        // This egg hatches based on surroundings (curse status), not turns
//        for (Exit exit : currentLocation.getExits()) {
//            Location surroundingLocation = exit.getDestination();
//            if (surroundingLocation.getGround().hasCapability(Status.CURSED_ENTITIES)) {
//                return true; // Golden Egg hatches if any surrounding tile has a CURSED_ENTITIES status
//            }
//        }
//        return false;
//    }


    @Override
    public void tick(Location currentLocation) {
        for (Exit exit : currentLocation.getExits()) {
            Location surroundingLocation = exit.getDestination();
            if (currentLocation.containsAnActor() && surroundingLocation.getGround().hasCapability(Status.CURSED_ENTITIES)) {
                GoldenBeetle newBeetle = new GoldenBeetle("Golden Beetle", 'b', 24);
                surroundingLocation.addActor(newBeetle);
                break;
            }
            else if (currentLocation.containsAnActor() && surroundingLocation.getGround().hasCapability(Status.GRACE_ENTITIES)) {
                OmenSheep newSheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                currentLocation.addActor(newSheep);
                break;
            }
            else if(currentLocation.containsAnActor()){
                SpiritGoats spiritGoats = new SpiritGoats("Spirit goats", 'y', 50, 10);
                currentLocation.addActor(spiritGoats);
                break;
            }
            currentLocation.removeItem(this);
        }
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return super.ifConsume(actor, location);
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        if(ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            return actor + " consumes Golden Egg, stamina increased by 20.";
        }
        return actor + "don't consumes golden egg";
    }
}
*/