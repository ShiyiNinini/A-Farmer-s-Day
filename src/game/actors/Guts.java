package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Ability;
import game.actions.ListenToAction;
import game.actions.WanderBehaviour;
import game.weapons.BareFist;

/**
 * Represents Guts, a powerful warrior NPC in the game.
 * Guts is an aggressive character who attacks other actors with high health points.
 * He is also capable of speaking, often expressing his battle-hungry nature through
 * aggressive monologues.
 * 
 * @author Wanyue Li
 * @see AttackNPC
 * @see Speakable
 * @see BareFist
 */
public class Guts extends AttackNPC implements Speakable {
    /**
     * The monologue system for Guts, containing his various dialogue options.
     */
    private Monologue monologue;

    /**
     * Constructor for Guts.
     * Initializes Guts with predefined stats (500 HP), his speaking ability,
     * and his basic weapon (BareFist). Also sets up his monologues.
     *
     * @param name        ignored as Guts always uses "Guts" as his name
     * @param displayChar ignored as Guts always uses 'g' as his display character
     * @param hitPoints   ignored as Guts always has 500 hit points
     */
    public Guts(String name, char displayChar, int hitPoints) {
        super("Guts", 'g', 500,false);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
        this.behaviours.add(new WanderBehaviour());
        this.weapon = new BareFist();
    }

    /**
     * Initializes Guts' monologues with his characteristic battle cries and taunts.
     * Sets up both his base monologues and conditional monologues.
     */
    private void initializeMonologues() {
        monologue.addBaseMonologue("RAAAAGH!");
        monologue.addBaseMonologue("I'LL CRUSH YOU ALL!");

        monologue.addConditionalMonologue("LOW_HEALTH",
                "WEAK! TOO WEAK TO FIGHT ME!");
    }

    /**
     * Returns a random monologue from Guts' available dialogues.
     * The returned monologue may be either a base monologue or a conditional one,
     * depending on the current game state.
     *
     * @param actor the actor Guts is speaking to
     * @param map   the game map where the interaction occurs
     * @return a randomly selected appropriate monologue
     */
    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        return monologue.getRandomMonologue(actor, map);
    }

    /**
     * Determines whether Guts can attack a given target.
     * Guts will only attack actors that:
     * 1. Are not himself
     * 2. Have more than 50 health points
     *
     * @param target the potential target Actor
     * @return true if the target meets the attack criteria, false otherwise
     */
    @Override
    protected boolean canAttack(Actor target) {
        return target != this &&
                target.getAttribute(BaseActorAttributes.HEALTH) > 50;
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        if (this.hasCapability(Ability.SPEAK_ABILITY)) {
            actions.add(new ListenToAction(this));
        }
        return actions;
    }
}
