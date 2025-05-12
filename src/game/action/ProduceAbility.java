package game.action;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

public interface ProduceAbility {
    boolean offSpring(Actor actor, Location location);

    String canProduction(Actor actor, Location location);

}
