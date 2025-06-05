package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.creatures.OmenSheep;

/**
 * A deadly Katana weapon that can be purchased, featuring a unique risk-reward mechanic.
 * Purchasing this weapon harms the buyer initially but grants long-term benefits.
 * Implements Purchasable for merchant transactions.
 * @author Shiyi Ni
 */
public class Katana extends WeaponItem implements Purchasable {
    /**
     * Constructor.
     */
    public Katana() {
        super("Katana", 'j', 50, "delivers", 60);
        this.addCapability(Status.TRADABLE);
    }

    /**
     * Returns the fixed purchase price of the Katana.
     * Can only sell by Sellen
     * @return 500 runes
     */
    @Override
    public int getPrice() {
        return 500;
    }

    /**
     * Applies the Katana's unique purchase effects:
     * Buyer loses 25 HP (symbolizing the blade's "curse")
     * Heals 10 HP (mitigating the penalty)
     * Increases max stamina by 20
     * Spawns an Omen Sheep near merchant
     *
     * @param buyer The actor purchasing the Katana (receives penalties/benefits)
     * @param map The game map (used to locate entities)
     * @param seller The merchant selling the weapon (triggers Omen Sheep spawn)
     */
    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.hurt(25);
        buyer.heal(10);
        buyer.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);

        if (seller != null) {
            Location sellerLocation = map.locationOf(seller);
            if (sellerLocation != null) {
                spawnOmenSheep(sellerLocation);
            }
        }
    }

    /**
     * Returns the actual item instance that will be added to the buyer's inventory.
     */
    @Override
    public Item getPurchased() {
        return this;
    }

    /**
     * Spawns an Omen Sheep at vacant adjacent location to the seller.
     * @param location The merchant's location (center point for spawning)
     */
    private void spawnOmenSheep(Location location) {
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (!destination.containsAnActor()) {
                destination.addActor(new OmenSheep("Omen Sheep", 'm', 75, 15,false));
                break;
            }
        }
    }
}