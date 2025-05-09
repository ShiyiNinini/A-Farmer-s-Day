package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Merchant;
import game.item.WeaponItem;

/**
 * A broadsword weapon that can be purchased from merchants in the game.
 * Extends WeaponItem and implements Purchasable interface to enable buying functionality.
 */
public class Broadsword extends WeaponItem implements Purchasable {
    private Merchant merchant;

    /**
     * Constructs a new Broadsword with default properties
     */
    public Broadsword() {
        super("Broadsword", 'b', 30, "slashes", 50);
    }

    /**
     * Gets the purchase price of the broadsword.
     * The price varies depending on which merchant is selling it.
     * @return 100 if sold by Merchant.SELLEN, 150 otherwise
     */
    @Override
    public int getPrice() {
        return merchant == Merchant.SELLEN ? 100 : 150;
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

        if (merchant == Merchant.SELLEN) {
            buyer.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 20);
        }
        if (merchant == Merchant.KALE) {
            buyer.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 30);
        }
    }
}

