package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.action.Ability;

public class Sellen extends BeAttackedNPC implements Speakable{
    private Monologue monologue;

    public Sellen(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.monologue = new Monologue();
        initializeMonologues();
        addCapability(Ability.SPEAK_ABILITY);
    }

    private void initializeMonologues() {
        monologue.addBaseMonologue("The academy casts out those it fears. Yet knowledge, like the stars, cannot be bound forever.");
        monologue.addBaseMonologue("You sense it too, don't you? The Glintstone hums, even now.");
    }

    @Override
    public String getRandomMonologue(Actor actor, GameMap map) {
        return monologue.getRandomMonologue(actor, map);
    }

}
