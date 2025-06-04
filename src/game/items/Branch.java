package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

public class Branch extends BossComponent {

    public Branch() {
        super("Branch", Status.BOSS_BRANCK);
    }

    @Override
    public String grow(Actor actor, GameMap map) {
        // Branch grows by adding either a new branch or a leaf (50% chance each)
        if (random.nextBoolean()) {
            // Grow a new branch
            Branch newBranch = new Branch();
            getComponents().add(newBranch);
            return getNameWithId() + " grows a new " + newBranch.getNameWithId();
        } else {
            // Grow a new leaf
            Leaf newLeaf = new Leaf();
            getComponents().add(newLeaf);
            return getNameWithId() + " grows a new " + newLeaf.getNameWithId();
        }
    }
}
