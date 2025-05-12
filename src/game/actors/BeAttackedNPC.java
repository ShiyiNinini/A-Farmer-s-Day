package game.actors;

import game.action.Ability;
import game.creature.NPC;

public abstract class BeAttackedNPC extends NPC {

    public BeAttackedNPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        addCapability(Ability.CAN_BE_ATTACKED);
    }
}
