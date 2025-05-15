package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.ConsumeAbility;
import game.action.ConsumeAction;

public class Egg extends Item implements ConsumeAbility {
    protected HatchingCondition hatchingCondition;

    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Egg(String name, char displayChar, boolean portable, HatchingCondition hatchingCondition) {
        super(name, displayChar, portable);
        this.hatchingCondition = hatchingCondition;
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.getItemInventory().contains(this);
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        actor.removeItemFromInventory(this);
        return actor + "consume finished!";
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }

    @Override
    public void tick(Location currentLocation) {
        hatchingCondition.tick(currentLocation, this);
    }
}