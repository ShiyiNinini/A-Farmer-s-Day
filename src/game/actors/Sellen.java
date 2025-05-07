package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.PurchaseAction;
import game.weapon.Broadsword;
import game.weapon.DragonslayerGreatsword;
import game.weapon.Katana;
import game.creature.NPC;

public class Sellen extends NPC {
    /**
     * Constructor.
     */
    public Sellen() {
        super("Sellen", 'S', 100);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();

        Broadsword broadsword = new Broadsword();
        broadsword.setFromSellen(true);
        actions.add(new PurchaseAction(broadsword, this));

        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword();
        dragonslayerGreatsword.setFromSellen(true);
        actions.add(new PurchaseAction(dragonslayerGreatsword, this));

        Katana katana = new Katana();
        actions.add(new PurchaseAction(katana, this));

        return actions;
    }
}