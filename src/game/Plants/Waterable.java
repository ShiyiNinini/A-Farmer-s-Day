package game.Plants;

import edu.monash.fit2099.engine.actors.Actor;

public interface Waterable {
    String water(Actor actor);

    int getRequiredWaterCount();
}
