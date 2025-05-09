package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;

public class Kale extends BeAttackedNPC implements Speakable{
    private Monologue monologue;

    public Kale(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
    }

    private void initializeMonologues() {
        monologue.addBaseMonologue("A merchant's life is a lonely one. But the roads… they whisper secrets to those who listen.");

        monologue.addConditionalMonologue("LOW_RUNES",
                "Ah, hard times, I see. Keep your head low and your blade sharp.");

        monologue.addConditionalMonologue("EMPTY_INVENTORY",
                "Not a scrap to your name? Even a farmer should carry a trinket or two.");

        monologue.addConditionalMonologue("SURROUND_BLIGHT",
                "Rest by the flame when you can, friend. These lands will wear you thin.");
    }

    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        return monologue.getRandomMonologue(actor, map);
    }

//    @Override
//    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
//        ActionList actions = new ActionList();
//
//        Broadsword broadsword = new Broadsword();
//        broadsword.setFromSellen(false);
//        actions.add(new PurchaseAction(this, broadsword));
//
//        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword();
//        dragonslayerGreatsword.setFromSellen(false);
//        actions.add(new PurchaseAction(this, dragonslayerGreatsword));
//
//        return actions;
//    }

}
