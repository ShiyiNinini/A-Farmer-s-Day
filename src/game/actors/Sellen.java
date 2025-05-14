package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.PurchaseAction;
import game.creature.NPC;
import game.weapon.Broadsword;
import game.weapon.DragonslayerGreatsword;
import game.weapon.Katana;

public class Sellen extends NPC implements Speakable{
    private Monologue monologue;

    public Sellen(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
        this.addCapability(Merchant.SELLEN);
    }

    private void initializeMonologues() {
        monologue.addBaseMonologue("The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.");
        monologue.addBaseMonologue("You sense it too, don't you? The Glintstone hums, even now.");
    }

    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        return monologue.getRandomMonologue(actor, map);
    }

    /**
     * Defines the purchase actions Sellen offers to other actors.
     * Currently, offers:
     * 1. Broadsword
     * 2. Dragonslayer Greatsword
     * 3. Katana
     *
     * @param otherActor The actor interacting with Sellen (farmer)
     * @param direction The direction of interaction
     * @param map The current game map
     * @return ActionList containing available purchase options
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        Broadsword broadsword = new Broadsword();
        actions.add(new PurchaseAction(broadsword, this));

        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword();
        actions.add(new PurchaseAction(dragonslayerGreatsword, this));

        Katana katana = new Katana();
        actions.add(new PurchaseAction(katana, this));

        return actions;
    }

}