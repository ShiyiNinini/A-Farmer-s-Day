package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.Ability;
import game.actions.ListenToAction;
import game.actions.PurchaseAction;
import game.actions.WanderBehaviour;
import game.items.WateringCan;
import game.weapons.Broadsword;
import game.weapons.DragonslayerGreatsword;
import game.actions.Monologue;

/**
 * Represents Kale, a merchant NPC in the game.
 * Kale is a lonely merchant who sells weapons to other actors.
 * He has various monologues that reflect his solitary life as a traveling merchant
 * and can offer different dialogues based on the player's condition.
 *
 * @author Wanyue Li
 * @see FavorabilityNPC
 * @see Speakable
 * @see PurchaseAction
 */
public class Kale extends FavorabilityNPC implements Speakable {
    /**
     * The monologue system for Kale, containing his various dialogue options.
     */
    private Monologue monologue;

    /**
     * Constructor for Kale.
     * Initializes Kale with the given parameters, sets up his speaking ability,
     * merchant status, and initializes his monologues.
     *
     * @param name        the name of Kale
     * @param displayChar the character that will represent Kale in the display
     * @param hitPoints   Kale's starting hit points
     */
    public Kale(String name, char displayChar, int hitPoints,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
        this.addCapability(Status.MERCHANT_KALE);
        this.behaviours.add(new WanderBehaviour());
    }

    /**
     * Initializes Kale's monologues with his characteristic merchant dialogues.
     * Sets up both his base monologue and various conditional monologues that
     * respond to different player states (low runes, empty inventory, etc.).
     */
    private void initializeMonologues() {
        // Basic monologue
        monologue.addBaseMonologue("A merchant's life is a lonely one. But the roads… they whisper secrets to those who listen.");

        // Conditional monologue
        monologue.addConditionalMonologue("LOW_RUNES", "Ah, hard times, I see. Keep your head low and your blade sharp.");
        monologue.addConditionalMonologue("EMPTY_INVENTORY", "Not a scrap to your name? Even a farmer should carry a trinket or two.");
        monologue.addConditionalMonologue("SURROUND_CURSE", "Rest by the flame when you can, friend. These lands will wear you thin.");
    }

    /**
     * Returns a random monologue from Kale's available dialogues.
     * The returned monologue may be either his base monologue or a conditional one,
     * depending on the current state of the interacting actor and the game world.
     *
     * @param actor the actor Kale is speaking to
     * @param map   the game map where the interaction occurs
     * @return a randomly selected appropriate monologue
     */
    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        // Check the status of player - conditional monologue
        if (actor.getBalance() < 500) {
            return monologue.getConditionalMonologue("LOW_RUNES");
        }

        if (actor.getItemInventory().isEmpty()) {
            return monologue.getConditionalMonologue("EMPTY_INVENTORY");
        }

        // check the surrounding environment
        Location actorLocation = map.locationOf(actor);
        if (actorLocation != null && actorLocation.getGround().hasCapability(Status.CURSED_ENTITIES)) {
            return monologue.getConditionalMonologue("SURROUND_CURSE");
        }

        // Basic monologue
        return monologue.getRandomMonologue(actor, map);
    }

    /**
     * Defines the purchase actions Kale offers to other actors.
     * Currently, offers:
     * 1. Broadsword
     * 2. Dragonslayer Greatsword
     * 3. Watering Can
     *
     * @param otherActor The actor interacting with Kale (farmer)
     * @param direction The direction of interaction
     * @param map The current game map
     * @return ActionList containing available purchase options
     * @author Shiyi Ni, Wanyue Li
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);

        Broadsword broadsword = new Broadsword(Status.MERCHANT_KALE);
        actions.add(new PurchaseAction(broadsword, this));

        DragonslayerGreatsword dragonslayerGreatsword = new DragonslayerGreatsword(Status.MERCHANT_KALE);
        actions.add(new PurchaseAction(dragonslayerGreatsword, this));

        // Add watering can for sale
        WateringCan wateringCan = new WateringCan();
        actions.add(new PurchaseAction(wateringCan, this));

        if (this.hasCapability(Ability.SPEAK_ABILITY)) {
            actions.add(new ListenToAction(this));
        }
        return actions;
    }
}