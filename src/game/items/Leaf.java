package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

public class Leaf extends BossComponent{

    public Leaf() {
        super("Leaf", Status.BOSS_LEAF);
    }

    @Override
    public String grow(Actor actor, GameMap map) {
        actor.heal(5);
        return getNameWithId() + " heals the boss for 5 HP";
    }
}
