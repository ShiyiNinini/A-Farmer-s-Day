package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.PurchaseAction;
import game.weapon.Broadsword;
import game.weapon.DragonslayerGreatsword;
import game.creature.NPC;

public class Kale extends NPC {
    /**
     * Constructor.
     */
    public Kale() {
        super("Kale", 'K', 100);
        this.addCapability(Merchant.KALE);
    }

    /**
     * Defines the purchase actions Kale offers to other actors.
     * Currently, offers:
     * 1. Broadsword
     * 2. Dragonslayer Greatsword
     *
     * @param otherActor The actor interacting with Kale (farmer)
     * @param direction The direction of interaction
     * @param map The current game map
     * @return ActionList containing available purchase options
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();

        Broadsword broadsword = new Broadsword();
        actions.add(new PurchaseAction(broadsword, this));

        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword();
        actions.add(new PurchaseAction(dragonslayerGreatsword, this));

        return actions;
    }
}