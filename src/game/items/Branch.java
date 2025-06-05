package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

public class Branch extends BossComponent {

    private boolean hasGrown = false;

    public Branch() {
        super("Branch", Status.BOSS_BRANCK);
    }

    @Override
    public String grow(Actor actor, GameMap map) {
        // Check if this branch has already grown
        if (hasGrown) {
            return "";  // Don't output anything for branches that can't grow
        }

        // Mark this branch as having grown
        hasGrown = true;

        StringBuilder result = new StringBuilder();
        result.append("Branch is growing...\n");

        // Branch grows by adding either a new branch or a leaf (50% chance each)
        if (random.nextBoolean()) {
            // Grow a new branch
            Branch newBranch = new Branch();
            getComponents().add(newBranch);
            result.append("It grows a Branch...\n");

            // New branch can immediately continue growing in the same turn
            String continuedGrowth = newBranch.growAndContinue(actor, map);
            if (!continuedGrowth.isEmpty()) {
                result.append("\n").append(continuedGrowth);
            }
        } else {
            // Grow a new leaf
            Leaf newLeaf = new Leaf();
            getComponents().add(newLeaf);
            result.append("It grows a Leaf...\n");
        }

        return result.toString();
    }

    /**
     * Allows a newly created branch to continue growing in the same turn.
     * This creates a chain reaction of growth for new branches.
     *
     * @param actor the actor performing the growth
     * @param map the game map
     * @return description of the continued growth
     */
    public String growAndContinue(Actor actor, GameMap map) {
        // Only grow if this branch hasn't grown yet (should always be true for new branches)
        if (!hasGrown) {
            return grow(actor, map);
        }
        return "";
    }

    /**
     * Returns whether this branch has already grown
     * @return true if the branch has grown, false otherwise
     */
    public boolean hasGrown() {
        return hasGrown;
    }
}
