package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.creature.GoldenBeetle;
import game.item.WeaponItem;

public class DragonslayerGreatsword extends WeaponItem implements Purchasable {
    private boolean fromSellen;

    /**
     * Constructor.
     */
    public DragonslayerGreatsword() {
        super("Dragonslayer Greatsword", 'D', 70, "strikes", 75);
    }

    @Override
    public int getPrice() {
        return fromSellen ? 1500 : 1700;
    }

    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 15);

        if (fromSellen) {
            Location buyerLocation = map.locationOf(buyer);
            if (buyerLocation != null) {
                spawnGoldenBeetle(buyerLocation);
            }
        } else {
            buyer.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
        }
    }

    private void spawnGoldenBeetle(Location location) {
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (!destination.containsAnActor()) {
                destination.addActor(new GoldenBeetle());
                break;
            }
        }
    }

    public void setFromSellen(boolean fromSellen) {
        this.fromSellen = fromSellen;
    }
}
