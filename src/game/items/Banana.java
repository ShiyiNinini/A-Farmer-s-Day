package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A banana fruit that can be consumed.
 * Eating a banana restores 50 stamina and increases maximum health by 20.
 *
 * @author Assistant
 */
public class Banana extends Fruit {

    /**
     * Constructor for Banana.
     */
    public Banana() {
        super("Banana", 'n', true);
    }

    public String canConsume(Actor actor, Location location){
        if(ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 50);
            actor.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            actor.removeItemFromInventory(this);
            return actor + " consumes Banana and stamina increased by 50.";
        }
        return actor + " cannot consume Banana.";
    }
}