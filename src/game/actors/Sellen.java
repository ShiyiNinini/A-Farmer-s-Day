package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Ability;
import game.actions.ListenToAction;
import game.actions.PurchaseAction;
import game.actions.WanderBehaviour;
import game.items.Axe;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;
import game.weapons.Katana;

/**
 * Represents Sellen, a merchant NPC in the game who specializes in selling weapons.
 * Sellen is a mysterious merchant with deep connections to the academy and Glintstone magic.
 * She offers a variety of powerful weapons for sale and shares cryptic knowledge through
 * her monologues about the academy and the nature of knowledge.
 *
 * @author Wanyue Li
 * @see FavorabilityNPC
 * @see Speakable
 * @see PurchaseAction
 */
public class Sellen extends FavorabilityNPC implements Speakable {
    /**
     * The monologue system for Sellen, containing her various dialogue options.
     */
    private Monologue monologue;

    /**
     * Constructor for Sellen.
     * Initializes Sellen with the given parameters, sets up her speaking ability,
     * merchant status, and initializes her monologues about the academy and Glintstone.
     *
     * @param name        the name of Sellen
     * @param displayChar the character that will represent Sellen in the display
     * @param hitPoints   Sellen's starting hit points
     */
    public Sellen(String name, char displayChar, int hitPoints,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
        this.addCapability(Status.MERCHANT_SELLEN);
        this.behaviours.add(new WanderBehaviour());
    }

    /**
     * Initializes Sellen's monologues with her characteristic dialogues about
     * the academy and Glintstone magic. Her monologues reflect her deep
     * knowledge of arcane matters and her complex relationship with the academy.
     */
    private void initializeMonologues() {
        monologue.addBaseMonologue("The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.");
        monologue.addBaseMonologue("You sense it too, don't you? The Glintstone hums, even now.");
    }

    /**
     * Returns a random monologue from Sellen's available dialogues.
     * Her monologues often contain cryptic references to the academy
     * and the nature of Glintstone magic.
     *
     * @param actor the actor Sellen is speaking to
     * @param map   the game map where the interaction occurs
     * @return a randomly selected monologue about the academy or Glintstone
     */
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
     * @author Shiyi Ni, Wanyue Li
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        Broadsword broadsword = new Broadsword(Status.MERCHANT_SELLEN);
        actions.add(new PurchaseAction(broadsword, this));

        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword(Status.MERCHANT_SELLEN);
        actions.add(new PurchaseAction(dragonslayerGreatsword, this));

        Katana katana = new Katana();
        actions.add(new PurchaseAction(katana, this));

        Axe axe = new Axe();
        actions.add(new PurchaseAction(axe, this));

        if (this.hasCapability(Ability.SPEAK_ABILITY)) {
            actions.add(new ListenToAction(this));
        }

        return actions;
    }
}