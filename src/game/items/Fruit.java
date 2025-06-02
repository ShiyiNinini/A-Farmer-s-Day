package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeAbility;
import game.actions.ConsumeAction;

/**
 * Abstract base class for all fruit items.
 * Fruits can be consumed to restore stamina and health.
 * 
 * @author Assistant
 */
public abstract class Fruit extends Item implements ConsumeAbility {
    
    /**
     * Constructor for Fruit.
     * 
     * @param name The name of the fruit
     * @param displayChar The character representing the fruit
     */
    public Fruit(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }
    
    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.getItemInventory().contains(this); // Fruits can always be consumed
    }
    
    @Override
    public String canConsume(Actor actor, Location location) {
        return canConsume(actor, location);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = super.allowableActions(owner, map);
        actions.add(new ConsumeAction(this));
        return actions;
    }
}