package game.action;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.weapon.Purchasable;

public class PurchaseAction extends Action {
    private Purchasable purchasable;
    private Actor merchant;

    public PurchaseAction(Purchasable purchasable, Actor merchant) {
        this.purchasable = purchasable;
        this.merchant = merchant;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        int price = purchasable.getPrice();

        if (actor.getBalance() < price) {
            return actor + " doesn't have enough runes to purchase " + purchasable;
        }
        actor.deductBalance(price);
        actor.addItemToInventory((Item) purchasable);

        purchasable.applyPurchase(actor, map, merchant);

        return actor + " has purchased " + purchasable;
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " purchases " + purchasable + " of " + purchasable.getPrice() + " from " + merchant;
    }
}
