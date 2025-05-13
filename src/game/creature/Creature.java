package game.creature;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.GameTime;
import game.actors.BeAttackedNPC;

public abstract class Creature extends BeAttackedNPC {
    protected GameTime gameTime;

    public Creature(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    public boolean isImmune() {
        return this.hasCapability(Ability.IMMUNE);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // If creature is not immune and have timer, then check the turnTimer
        if (!isImmune() && gameTime != null) {
            if (gameTime.turnTimer(this, map)) {
                return new DoNothingAction();
            }
        }
        return super.playTurn(actions, lastAction, map, display);
    }
}
