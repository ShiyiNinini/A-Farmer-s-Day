package game.actors;

import edu.monash.fit2099.demo.huntsman.AttackAction;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.action.Ability;
import game.creature.NPC;

public abstract class AttackNPC extends NPC {
    protected Weapon weapon;

    public AttackNPC(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        addCapability(Status.HOSTILE_TO_ENEMY);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        // Check if surrounding have attack target
        Location location = map.locationOf(this);
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                if (canAttack(target)) {
                    return new AttackAction(target, "around", weapon);
                }
            }
        }
        // If there is no target, keep wander moving
        return super.playTurn(actions, lastAction, map, display);
    }

    protected abstract boolean canAttack(Actor target);
}
