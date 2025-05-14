package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.ConsumeAbility;
import game.action.ConsumeAction;
import game.actors.Status;
import game.creature.GoldenBeetle;
import game.creature.OmenSheep;

public class OmenSheepEgg extends Egg {
    private int turnCount = 0;
    private static final int MAX_TURN_COUNT = 3;

    public OmenSheepEgg() {
        super("Omen Sheep Egg", '0', true);
    }

    @Override
    public void tick(Location currentLocation){
        for(Exit exit : currentLocation.getExits()) {
            if (!currentLocation.containsAnActor() && exit.getDestination().getGround().hasCapability(Status.GRACE_ENTITIES)) {
                OmenSheep newSheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                currentLocation.addActor(newSheep);
                currentLocation.removeItem(this);
            } else {
                turnCount++;
                if (turnCount >= MAX_TURN_COUNT){
                    if (!currentLocation.containsAnActor() && exit.getDestination().getGround().hasCapability(Status.CURSED_ENTITIES)) {
                        GoldenBeetle goldenBeetle = new GoldenBeetle("Golden Beetle", 'b', 25);
                        currentLocation.addActor(goldenBeetle);
                        currentLocation.removeItem(this);
                        }
                    else {
                        OmenSheep newSheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                        currentLocation.addActor(newSheep);
                        currentLocation.removeItem(this);
                    }
                }
            }
        }
    }

    @Override
    public void tick(Location currentLocation, Actor actor) {
        turnCount = 0;
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return super.ifConsume(actor, location);
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        if (ifConsume(actor, location)){
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 10);
            return actor + "consume omen sheep egg, so Max HP add 20";
        }
        return actor + "don't consumes omen sheep egg";
    }
}
