package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

/**
 * A leaf component that can be attached to boss creatures.
 * Leaves are one of the two main types of boss components and provide
 * healing abilities to the boss creature that owns them.
 *
 * Key characteristics:
 * - Provides healing when the grow() method is called
 * - Each leaf heals the boss for 5 HP when activated
 * - Contributes 1 damage point to the boss's total damage
 * - Terminal component (cannot grow additional sub-components)
 * - Lighter weight compared to branches in the component hierarchy
 *
 * Healing behavior:
 * - When grow() is called, immediately heals the owning actor for 5 HP
 * - Can be called multiple times (no growth limitation like branches)
 * - Healing is applied directly to the actor parameter
 *
 * Usage in boss systems:
 * - Created during boss growth phases
 * - Can be attached directly to bosses or as sub-components of branches
 * - Provides sustainable healing for bosses during combat
 *
 * @see BossComponent
 * @see Branch
 * @author Yang Derun
 */
public class Leaf extends BossComponent {

    /**
     * Constructor for creating a new leaf component.
     * Initializes the leaf with BOSS_LEAF type.
     */
    public Leaf() {
        super("Leaf", Status.BOSS_LEAF);
    }

    /**
     * Executes the healing behavior for this leaf.
     * When called, this method heals the specified actor for 5 hit points.
     * Unlike branches, leaves can be activated multiple times for healing.
     *
     * This method is typically called during boss growth phases where
     * existing leaves provide healing to sustain the boss during combat.
     *
     * @param actor the actor to heal (typically the boss that owns this leaf)
     * @param map   the game map (not used by leaf healing but required by interface)
     * @return a string describing the healing effect performed
     */
    @Override
    public String grow(Actor actor, GameMap map) {
        actor.heal(5);
        return getName() + " heals the boss for 5 HP";
    }
}
