package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.WaterAction;
import game.weapons.Purchasable;
import game.actors.Status;

/**
 * A watering can item that can be purchased from Kale and used to water plants.
 * 
 * @author Assistant
 */
public class WateringCan extends Item implements Purchasable {

    /***
     * Constructor.
     */
    public WateringCan() {
        super("Watering Can", 'w', true);
        this.addCapability(Status.CAN);
    }


    @Override
    public int getPrice() {
        return 250;
    }
    
    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.hurt(10);
        buyer.addItemToInventory(this);
    }
    
    @Override
    public Item getPurchased() {
        return this;
    }
} 