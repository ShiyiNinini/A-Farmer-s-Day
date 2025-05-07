package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.item.WeaponItem;

public class Broadsword extends WeaponItem implements Purchasable {
    private boolean fromSellen;

    public Broadsword() {
        super("Broadsword", 'b', 30, "slashes", 50);
    }

    @Override
    public int getPrice() {
        return fromSellen ? 100 : 150;
    }

    @Override
    public void applyPurchase(Actor buyer, GameMap map, Actor seller) {
        buyer.heal(10);

        if (fromSellen) {
            buyer.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 20);
        } else {
            buyer.modifyAttributeMaximum(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 30);
        }
    }

    public void setFromSellen(boolean fromSellen) {
        this.fromSellen = fromSellen;
    }
}

