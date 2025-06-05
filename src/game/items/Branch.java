package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

/**
 * A branch component that can be attached to boss creatures.
 * Branches are one of the two main types of boss components and have the ability
 * to grow additional sub-components (either more branches or leaves).
 *
 * Key characteristics:
 * - Can only grow once per branch instance (controlled by hasGrown flag)
 * - When growing, has a 50% chance to create a branch or leaf
 * - Newly created branches can immediately continue growing in the same turn
 * - Contributes 3 damage points to the boss's total damage
 * - Forms a tree structure by containing sub-components
 *
 * Growth behavior:
 * - Each branch can grow exactly once
 * - Growth creates either a new Branch or Leaf (random choice)
 * - New branches can chain-grow in the same turn via growAndContinue()
 * - Already grown branches return empty string when asked to grow again
 *
 * @author Yang Derun
 * @see BossComponent
 * @see Leaf
 */
public class Branch extends BossComponent {

    /**
     * Flag to track whether this branch has already grown.
     * Prevents branches from growing multiple times.
     */
    private boolean hasGrown = false;

    /**
     * Constructor for creating a new branch component.
     * Initializes the branch with BOSS_BRANCH type and sets it as not yet grown.
     */
    public Branch() {
        super("Branch", Status.BOSS_BRANCK);
    }

    /**
     * Executes the growth behavior for this branch.
     * If the branch has not yet grown, it will create a new sub-component
     * (either another branch or a leaf) and mark itself as grown.
     *
     * Growth process:
     * 1. Check if branch has already grown (if so, return empty string)
     * 2. Mark branch as grown to prevent future growth
     * 3. Randomly choose to create either a Branch or Leaf (50% each)
     * 4. Add the new component to this branch's sub-components
     * 5. If a new branch was created, allow it to continue growing immediately
     *
     * @param actor the actor that owns this branch
     * @param map   the game map
     * @return a string describing the growth result, or empty string if already grown
     */
    @Override
    public String grow(Actor actor, GameMap map) {
        hasGrown = true;

        StringBuilder result = new StringBuilder();
        result.append("Branch is growing...\n");

        if (random.nextBoolean()) {

            Branch newBranch = new Branch();
            getComponents().add(newBranch);
            result.append("It grows a Branch...\n");

            String continuedGrowth = newBranch.growAndContinue(actor, map);
            if (!continuedGrowth.isEmpty()) {
                result.append("\n").append(continuedGrowth);
            }
        } else {
            Leaf newLeaf = new Leaf();
            getComponents().add(newLeaf);
            result.append("It grows a Leaf...\n");
        }

        return result.toString();
    }

    /**
     * Allows a newly created branch to continue growing in the same turn.
     * This method enables chain reactions of growth where new branches can
     * immediately grow additional components.
     *
     * This is typically called on branches that were just created during
     * another component's growth phase, allowing for dynamic expansion
     * of the component tree in a single growth cycle.
     *
     * @param actor the actor performing the growth
     * @param map   the game map
     * @return description of the continued growth, or empty string if already grown
     */
    public String growAndContinue(Actor actor, GameMap map) {
        // Only grow if this branch hasn't grown yet (should always be true for new branches)
        if (!hasGrown) {
            return grow(actor, map);
        }
        return "";
    }

    /**
     * Checks whether this branch has already undergone its growth phase.
     * Used to prevent branches from growing multiple times and to determine
     * if a branch is eligible for growth.
     *
     * @return true if the branch has grown, false otherwise
     */
    public boolean hasGrown() {
        return hasGrown;
    }
}
