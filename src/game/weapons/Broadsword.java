package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

/**
 * A broadsword weapon that can be purchased from merchants in the game.
 * Extends WeaponItem and implements Purchasable interface to enable buying functionality.
 * @author Shiyi Ni, Li Wanyue
 */
public class Broadsword extends WeaponItem implements Purchasable {
    private Status status;

    /**
     * Constructs a new Broadsword with default properties
     * @param merchantStatus The status of the merchant selling this weapon
     */
    public Broadsword(Status merchantStatus) {
        super("Broadsword", 'b', 30, "slashes", 50);
        this.status = merchantStatus;
        this.addCapability(Status.TRADABLE);
    }

    /**
     * Gets the purchase price of the broadsword.
     * The price varies depending on which merchant is selling it.
     * @return 100 if sold by Merchant.SELLEN, 150 otherwise
     */
    @Override
    public int getPrice() {
        if (status == Status.MERCHANT_SELLEN) {
            return 100;
        }

        if (status == Status.MERCHANT_KALE) {
            return 150;
        }
        return 0;
    }

    /**
     * Applies the effects of purchasing this broadsword.
     * - heals the buyer for 10 HP
     * - If sold by SELLEN: increases max health by 20
     * - Kale: increases max stamina by 30
     * @param buyer The actor purchasing the broadsword
     * @param map The game map where the transaction occurs
     * @param seller The merchant selling the broadsword
     */
    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.heal(10);

        if (status == Status.MERCHANT_SELLEN) {
            buyer.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 20);
        }
        if (status == Status.MERCHANT_KALE) {
            buyer.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 30);
        }
    }

    /**
     * Returns the actual item instance that will be added to the buyer's inventory.
     */
    @Override
    public Item getPurchased() {
        return this;
    }
}

