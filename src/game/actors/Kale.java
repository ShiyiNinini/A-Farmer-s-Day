package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.action.PurchaseAction;
import game.creature.NPC;
import game.weapon.Broadsword;
import game.weapon.DragonslayerGreatsword;

public class Kale extends NPC implements Speakable{
    /**
     * Constructor.
     */
    private Monologue monologue;

    public Kale(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
        this.addCapability(Merchant.KALE);
    }

    private void initializeMonologues() {
        monologue.addBaseMonologue("A merchant's life is a lonely one. But the roads… they whisper secrets to those who listen.");

        monologue.addConditionalMonologue("LOW_RUNES",
                "Ah, hard times, I see. Keep your head low and your blade sharp.");

        monologue.addConditionalMonologue("EMPTY_INVENTORY",
                "Not a scrap to your name? Even a farmer should carry a trinket or two.");

        monologue.addConditionalMonologue("SURROUND_CURSE",
                "Rest by the flame when you can, friend. These lands will wear you thin.");
    }

    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        return monologue.getRandomMonologue(actor, map);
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
        ActionList actions = super.allowableActions(otherActor, direction, map);

        Broadsword broadsword = new Broadsword();
        actions.add(new PurchaseAction(broadsword, this));

        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword();
        actions.add(new PurchaseAction(dragonslayerGreatsword, this));

        return actions;
    }

}