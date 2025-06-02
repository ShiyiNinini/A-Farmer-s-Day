package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

/**
 * An apple fruit that can be consumed.
 * Eating an apple restores 20 stamina and 10 health.
 *
 * @author Assistant
 */
public class Apple extends Fruit {

    /**
     * Constructor for Apple.
     */
    public Apple() {
        super("Apple", 'a', true);
    }

    public String canConsume(Actor actor, Location location){
        if(ifConsume(actor, location)){
            actor.heal(10);
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            actor.removeItemFromInventory(this);
            return actor + " consumes Apple, hp increased by 10 and stamina increased by 20.";
        }
        return actor + " cannot consume Apple.";
    }
}