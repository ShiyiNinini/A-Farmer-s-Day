package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.ConsumeAbility;
import game.action.ConsumeAction;
import game.actors.Status;


public abstract class Egg extends Item implements ConsumeAbility {

    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Egg(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.getItemInventory().contains(this);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return super.allowableActions(owner, map);
    }

}