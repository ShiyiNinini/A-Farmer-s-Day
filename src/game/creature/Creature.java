package game.creature;

import game.actors.BeAttackedNPC;

public abstract class Creature extends BeAttackedNPC {
    public Creature(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }
}
