package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.creature.OmenSheep;
import game.item.WeaponItem;

public class Katana extends WeaponItem implements Purchasable {
    /**
     * Constructor.
     */
    public Katana() {
        super("Katana", 'j', 50, "delivers", 60);
    }

    @Override
    public int getPrice() {
        return 500;
    }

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

    private void spawnOmenSheep(Location location) {
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (!destination.containsAnActor()) {
                destination.addActor(new OmenSheep("Omen Sheep", 'm', 75, 15));
                break;
            }
        }
    }
}