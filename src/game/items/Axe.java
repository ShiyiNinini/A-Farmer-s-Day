package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;
import game.weapons.Purchasable;

/**
 * Represents an axe item that can be purchased and used by actors.
 * The axe is a tool required for chopping or harvesting trees in the game.
 * It is purchasable from merchants and grants the {@link game.actors.Status#AXE} capability
 * to the actor who owns it.
 * Purchasing an axe costs 200 runes and reduces the buyer's stamina by 20.
 *
 * @author Shiyi Ni
 */
public class Axe extends Item implements Purchasable {
    /***
     * Constructor.
     */
    public Axe() {
        super("Axe", 'e', true);
        this.addCapability(Status.AXE);
    }

    /**
     * Returns the purchase price of the axe.
     *
     * @return 200, the price in runes
     */
    @Override
    public int getPrice() {
        return 200;
    }

    /**
     * Applies the effects of purchasing the axe.
     * When purchased, the buyer's stamina is decreased by 20 and the axe is added to their inventory.
     *
     * @param buyer The actor purchasing the axe
     * @param map The game map where the transaction occurs
     * @param seller The merchant selling the axe
     */
    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, 20);
        buyer.addItemToInventory(this);
    }

    /**
     * Returns the actual axe item instance that will be added to the buyer's inventory.
     *
     * @return This axe item
     */
    @Override
    public Item getPurchased() {
        return this;
    }
}
