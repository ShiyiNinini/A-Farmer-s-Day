package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A banana fruit that can be consumed.
 * Eating a banana restores 50 stamina and increases maximum health by 20.
 *
 * @author Shiyi Ni
 */
public class Banana extends Fruit {

    /**
     * Constructor for Banana.
     */
    public Banana() {
        super("Banana", 'n', true);
    }

    /**
     * Consumes the banana, restoring stamina and increasing maximum health for the actor if possible.
     * If the actor has the banana in their inventory, consuming it will:
     * Increase stamina by 50 points
     * Increase maximum health by 20 points
     * Remove the banana from the actor's inventory
     *
     * @param actor The actor consuming the banana
     * @param location The location where the consumption occurs
     * @return A string describing the result of the consumption
     */
    public String canConsume(Actor actor, Location location){
        if(ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 50);
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 20);
            actor.removeItemFromInventory(this);
            return actor + " consumes Banana and stamina increased by 50.";
        }
        return actor + " cannot consume Banana.";
    }
}