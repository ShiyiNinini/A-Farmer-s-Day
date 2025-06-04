package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface GrowAbility {
    String canGrow(Actor actor, GameMap map);
}