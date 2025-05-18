package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapons.Purchasable;
import game.weapons.WeaponItem;

import java.util.List;

/**
 * An action representing the purchase of a Purchasable item from a merchant.
 * Handles the transaction logic including balance checking, payment processing
 * @author Shiyi Ni
 */
public class PurchaseAction extends Action {
    private Purchasable purchasable;
    private Actor merchant;

    /**
     * Creates a new PurchaseAction for the specified item and merchant.
     * @param purchasable The item to be purchased (must also be an Item)
     * @param merchant The merchant selling the item
     */
    public PurchaseAction(Purchasable purchasable, Actor merchant) {
        this.purchasable = purchasable;
        this.merchant = merchant;
    }

    /**
     * Executes the purchase transaction:
     * 1. Checks if buyer has sufficient funds
     * 2. Deducts payment from buyer's balance
     * 3. Adds item to buyer's inventory
     * 4. Applies any special purchase effects
     *
     * @param actor The actor attempting to make the purchase
     * @param map The game map where transaction occurs
     * @return String describing the transaction result
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        int price = purchasable.getPrice();

        if (actor.getBalance() < price) {
            return actor + " doesn't have enough runes to purchase " + purchasable;
        }
        actor.deductBalance(price);

        WeaponItem purchasedItem = purchasable.getPurchased();

        List<Item> inventory = actor.getItemInventory();
        boolean foundSameWeapon = false;

//        if existed, just add the quantity
        for (Item item : inventory) {
            if (item.getClass().equals(purchasedItem.getClass())) {
                purchasedItem.increaseQuantity(1);
                foundSameWeapon = true;
                break;
            }
        }

//        if not exist, add it to inventory
        if (!foundSameWeapon) {
            actor.addItemToInventory(purchasedItem);
        }

        purchasable.applyPurchase(actor, map, merchant);

        return actor + " has purchased " + purchasable;
    }

    /**
     * Provides a menu description of this purchase action.
     * @param actor The actor considering the purchase
     * @return String describing the potential purchase
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " purchases " + purchasable + " of " + purchasable.getPrice() + " from " + merchant;
    }
}
