package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;
import game.weapon.BareFist;


public class Guts extends AttackNPC implements Speakable{
    private Monologue monologue;

    public Guts(String name, char displayChar, int hitPoints) {
        super("Guts", 'g', 500);
        this.monologue = new Monologue();
        initializeMonologues();
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        addCapability(Ability.SPEAK_ABILITY);
        this.weapon = new BareFist();
    }

    private void initializeMonologues() {
        monologue.addBaseMonologue("RAAAAGH!");
        monologue.addBaseMonologue("I'LL CRUSH YOU ALL!");

        monologue.addConditionalMonologue("LOW_HEALTH",
                "WEAK! TOO WEAK TO FIGHT ME!");
    }

    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        return monologue.getRandomMonologue(actor, map);
    }

    @Override
    protected boolean canAttack(Actor target) {

        return target != this &&
                target.getAttribute(BaseActorAttributes.HEALTH) > 50;
    }
}
