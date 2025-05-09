package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Merchant;
import game.creature.GoldenBeetle;
import game.item.WeaponItem;

/**
 * A powerful greatsword specialized for slaying dragons, which can be purchased from merchants.
 * Implements the Purchasable interface to support in-game transactions.
 * Grants bonus effects upon purchase, depending on the merchant.
 */
public class DragonslayerGreatsword extends WeaponItem implements Purchasable {
    private Merchant merchant;

    /**
     * Constructor.
     */
    public DragonslayerGreatsword() {
        super("Dragonslayer Greatsword", 'D', 70, "strikes", 75);
    }

    /**
     * Gets the purchase price of the greatsword.
     * - Cheaper when sold by Sellen (1500)
     * - More expensive Kale (1700)
     * @return The price in gold
     */
    @Override
    public int getPrice() {
        return merchant == Merchant.SELLEN ? 1500 : 1700;
    }

    /**
     * Applies effects when the greatsword is purchased:
     * - increases the buyer's max health by 15
     * - If sold by Sellen: spawns a Golden Beetle near the buyer
     * - Kale: increases current stamina by 20
     * @param buyer The actor purchasing the weapon
     * @param map The current game map
     * @param seller The merchant selling the weapon
     */
    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 15);

        if (merchant == Merchant.SELLEN ) {
            Location buyerLocation = map.locationOf(buyer);
            if (buyerLocation != null) {
                spawnGoldenBeetle(buyerLocation);
            }
        }
        if (merchant == Merchant.KALE) {
            buyer.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
        }
    }

    /**
     * Spawns a Golden Beetle at available adjacent location.
     * @param location The center location around which to spawn the beetle
     */
    private void spawnGoldenBeetle(Location location) {
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (!destination.containsAnActor()) {
                destination.addActor(new GoldenBeetle("Golden Beetle", 'b', 25, 5));
                break;
            }
        }
    }
}
