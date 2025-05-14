package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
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
}
