package game.action;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.creature.SpiritGoats;

public class SpiritGoatsAction implements ProduceAbility {
//    private ProduceAbility produceAbility;

    @Override
    public boolean offSpring(Actor actor, Location location) {
        for (Exit exit : location.getExits()) {
            Location nextLocation = exit.getDestination();
            Ground ground = nextLocation.getGround();
            if (ground.hasCapability(Status.GRACE_INHERITREE)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String canProduction(Actor actor, Location location) {
        if (this.offSpring(actor, location)){
            for (Exit exit: location.getExits()){
                Location nextLocation = exit.getDestination();
                if(!nextLocation.containsAnActor()){
                    SpiritGoats newGoats = new SpiritGoats("Spirit Goat", 'y', 50, 10);
                    nextLocation.addActor(newGoats);
                    return actor + " produced a new Spirit Goat.";
                }
            }
            return actor + " tried to produce a Spirit Goat but found no empty space.";
        }
        return "Spirit Goat production new Spirit Goat.";
    }
}
