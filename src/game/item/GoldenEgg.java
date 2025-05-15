package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;

public class GoldenEgg extends Egg {
    public GoldenEgg() {
        super("Golden Egg", '0', true, new HatchingCondition("GoldenEgg", -1));
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        if(ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            return actor + " consumes Golden Egg, stamina increased by 20.";
        }
        return actor + " don't consumes golden egg";
    }
}
