package game.action;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;

public interface ConsumeAbility {
    boolean ifConsume(Actor actor, Location location);
    String canConsume(Actor actor, Location location);
}
