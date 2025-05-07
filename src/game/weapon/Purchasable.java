package game.weapon;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public interface Purchasable {
    int getPrice();

    void applyPurchase(Actor buyer, GameMap map, Actor seller);
}
