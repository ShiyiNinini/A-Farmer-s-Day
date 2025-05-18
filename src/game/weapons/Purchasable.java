package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An interface defining the contract for items that can be bought or sold in the game.
 * Classes implementing this interface must provide pricing logic and purchase effects.
 * @author Shiyi Ni
 */
public interface Purchasable {

    /**
     * Gets the purchase price of the item.
     *
     * @return The price in runes.
     */
    int getPrice();

    /**
     * Applies effects when the item is purchased.
     *
     * @param buyer The actor purchasing the item
     * @param map The game map where the transaction occurs
     * @param seller The merchant selling the item
     */
    void applyPurchase(Actor buyer, GameMap map, Actor seller);

    /**
     * Returns the actual weapon item instance that will be added to the buyer's inventory.
     * This method provides a way to access the purchasable object in its Item form,
     * allowing PurchaseAction to handle inventory management without hardcoding.
     *
     * @return The WeaponItem instance that represents this purchasable object
     */
    WeaponItem getPurchased();
}
