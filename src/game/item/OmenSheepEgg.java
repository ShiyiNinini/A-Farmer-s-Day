package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

public class OmenSheepEgg extends Egg {
    public OmenSheepEgg() {
        super("Omen Sheep Egg", '0', true, new HatchingCondition(3, EggType.OMEN_SHEEP));
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        if (ifConsume(actor, location)){
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 10);
            actor.removeItemFromInventory(this);
            return actor + " consume omen sheep egg, so Max HP add 20";
        }
        return actor + " cannot consume Golden Egg";
    }
}
