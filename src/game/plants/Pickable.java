package game.plants;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;


public interface Pickable {
    String crop(Actor actor, GameMap map);

    int getHarvestStaminaCost();
}
