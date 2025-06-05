package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Ability;
import game.actions.ListenToAction;
import game.actions.WanderBehaviour;
import game.weapons.BareFist;
import game.actions.Monologue;

import java.util.Random;

/**
 * Represents Guts, a berserk warrior in the game.
 * Guts will attack anything that moves that has more than 50 HP.
 * He uses his bare fists in combat, dealing 25 damage with a 50% hit rate.
 * 
 * @author Wanyue Li
 * @see AttackNPC
 * @see Speakable
 */
public class Guts extends AttackNPC implements Speakable {
    private final Monologue monologue;
    private final Random random;

    /**
     * Constructor for Guts.
     */
    public Guts(String name, char displayChar, int hitPoints, boolean randomBehaviour) {
        super("Guts", 'g', 500,false);
        this.monologue = new Monologue();
        this.random = new Random();
        initializeMonologues();
        this.behaviours.add(new WanderBehaviour());
        addCapability(Ability.SPEAK_ABILITY);
        this.weapon = new BareFist();
    }

    /**
     * Initializes Guts's monologues.
     */
    private void initializeMonologues() {
        // Basic monologue
        monologue.addBaseMonologue("RAAAAGH!");
        monologue.addBaseMonologue("I'LL CRUSH YOU ALL!");
        
        // conditional monologue
        monologue.addConditionalMonologue("LOW_HEALTH", "WEAK! TOO WEAK TO FIGHT ME!");
    }

    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        if (actor.getAttribute(BaseActorAttributes.HEALTH) < 50) {
            return monologue.getConditionalMonologue("LOW_HEALTH");
        }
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
