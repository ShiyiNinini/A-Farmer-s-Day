package game.Plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


public interface Pickable {
    String harvest(Actor actor, GameMap map);

    int getHarvestStaminaCost();
}
