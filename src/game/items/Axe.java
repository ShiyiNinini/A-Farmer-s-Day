package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;
import game.weapons.Purchasable;

public class Axe extends Item implements Purchasable {
    /***
     * Constructor.
     */
    public Axe() {
        super("Axe", 'e', true);
        this.addCapability(Status.AXE);
    }

    @Override
    public int getPrice() {
        return 200;
    }

    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 20);
        buyer.addItemToInventory(this);
    }

    @Override
    public Item getPurchased() {
        return this;
    }
}
