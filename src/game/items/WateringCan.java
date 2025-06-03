package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.Purchasable;
import game.actors.Status;

/**
 * A watering can item that can be purchased from Kale and used to water plants.
 *  * The watering can is required to water plants and trees in the game.
 *  * It is purchasable from merchants (such as Kale) and grants the {@link game.actors.Status#CAN} capability
 *  * to the actor who owns it.
 *
 * @author Shiyi Ni
 */
public class WateringCan extends Item implements Purchasable {

    /***
     * Constructor.
     */
    public WateringCan() {
        super("Watering Can", 'w', true);
        this.addCapability(Status.CAN);
    }

    /**
     * Returns the purchase price of the watering can.
     *
     * @return 250, the price in runes
     */
    @Override
    public int getPrice() {
        return 250;
    }

    /**
     * Applies the effects of purchasing the watering can.
     * When purchased, the buyer loses 10 health and the watering can is added to their inventory.
     *
     * @param buyer The actor purchasing the watering can
     * @param map The game map where the transaction occurs
     * @param seller The merchant selling the watering can
     */
    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.hurt(10);
        buyer.addItemToInventory(this);
    }

    /**
     * Returns the actual watering can item instance that will be added to the buyer's inventory.
     *
     * @return This watering can item
     */
    @Override
    public Item getPurchased() {
        return this;
    }
} 