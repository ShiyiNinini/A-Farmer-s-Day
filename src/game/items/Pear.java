package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A pear fruit that can be consumed.
 * Eating a pear restores 35 stamina.
 *
 * @author Assistant
 */
public class Pear extends Fruit {

    /**
     * Constructor for Pear.
     */
    public Pear() {
        super("Pear", 'p', true);
    }

    public String canConsume(Actor actor, Location location){
        if(ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 35);
            actor.removeItemFromInventory(this);
            return actor + " consumes Pear and stamina increased by 35.";
        }
        return actor + " cannot consume Banana.";
    }
}