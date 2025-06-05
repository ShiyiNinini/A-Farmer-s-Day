package game.creatures;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.GrowAbility;
import game.actions.GrowAction;
import game.actors.AttackNPC;
import game.actors.Status;
import game.items.BossComponent;
import game.items.Branch;
import game.items.Leaf;
import game.weapons.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Limveld is a powerful boss creature that cannot move around.
 * It stays in one location but can attack nearby players and grows stronger when no players are nearby.
 *
 * This boss implements a growing mechanism where it can develop branches and leaves as components.
 * Each component contributes to the boss's overall power:
 * - Branches contribute 3 damage points each and can grow further components
 * - Leaves contribute 1 damage point each and provide healing (5 HP per leaf per turn)
 *
 * Behavior:
 * - If a player is adjacent, attacks with damage based on accumulated components and 75% accuracy
 * - If no player is nearby, grows stronger by adding new branches or leaves
 * - Cannot move or wander around - remains stationary
 * - Heals from existing leaves during growth phases
 *
 * @author Yang Derun
 * @see AttackNPC
 * @see GrowAbility
 * @see BossComponent
 */
public class BedOfChaos extends AttackNPC implements GrowAbility {

    /**
     * List of all components (branches and leaves) attached to this boss
     */
    private List<BossComponent> components = new ArrayList<>();

    /**
     * Random number generator for determining growth type
     */
    private Random random = new Random();

    /**
     * Current count of leaf components (for tracking purposes)
     */
    private int leafCount = 0;

    /**
     * Current count of branch components (for tracking purposes)
     */
    private int branchCount = 0;

    /**
     * Constructor for Limveld boss.
     * Initializes with high health and a powerful intrinsic weapon.
     *
     * @param name        the name of the boss
     * @param displayChar the character to display on the map
     * @param hitPoints   the starting hit points
     */
    public BedOfChaos(String name, char displayChar, int hitPoints, boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.setIntrinsicWeapon(new LimveldWeapons(this));
        this.weapon = this.getIntrinsicWeapon();
    }

    /**
     * Determines if this boss can attack the given target.
     * Attacks all actors except other bosses or NPCs that should not be attacked.
     *
     * @param target the potential target to attack
     * @return true if the target can be attacked, false otherwise
     */
    @Override
    protected boolean canAttack(Actor target) {
        // Can attack any actor that is not this boss itself
        return target != this;
    }

    /**
     * Determines the action for this turn.
     * If a player is nearby, attempts to attack. Otherwise, grows stronger.
     *
     * @param actions    list of possible actions
     * @param lastAction the previous action performed
     * @param map        the game map
     * @param display    the display handler
     * @return the action to perform this turn
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Action attackAction = super.playTurn(actions, lastAction, map, display);

        if (isPlayerNearby(map)) {
            return attackAction;
        }

        return new GrowAction(this);
    }

    /**
     * Executes the growth behavior for this boss.
     * Heals from existing leaves, processes branch growth, and adds a new component.
     * New branches can immediately continue growing in the same turn.
     *
     * @param actor the actor performing the growth (this boss)
     * @param map   the game map
     * @return a string describing the growth results
     */
    @Override
    public String canGrow(Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        int currentLeafCount = countLeavesRecursively();
        if (currentLeafCount > 0) {
            int totalHealing = currentLeafCount * 5;
            actor.heal(totalHealing);
            result.append(actor.toString()).append(" heals ").append(totalHealing).append(" HP from ").append(currentLeafCount).append(" leaves!\n");
        }

        String branchGrowthResult = processAllBranchGrowth(actor, map);
        if (!branchGrowthResult.isEmpty()) {
            result.append(branchGrowthResult);
        }

        result.append(actor.toString()).append(" is growing...\n");

        if (random.nextBoolean()) {
            Branch newBranch = new Branch();
            components.add(newBranch);
            branchCount++;
            result.append("It grows a Branch...\n");

            String continuedGrowth = newBranch.growAndContinue(actor, map);
            if (!continuedGrowth.isEmpty()) {
                result.append("\n").append(continuedGrowth);
                updateCountsFromGrowthResult(continuedGrowth);
            }
        } else {
            Leaf newLeaf = new Leaf();
            components.add(newLeaf);
            leafCount++;
            result.append("It grows a Leaf...\n");
        }

        return result.toString().trim();
    }

    /**
     * Recursively counts all leaves in the component tree.
     * This includes leaves directly attached to the boss and leaves on branches.
     *
     * @return the total number of leaves across all components
     */
    private int countLeavesRecursively() {
        int count = 0;
        for (BossComponent component : components) {
            count += countLeavesInComponent(component);
        }
        return count;
    }

    /**
     * Recursively counts leaves in a component and its sub-components.
     * Used as a helper method for counting the total leaf count.
     *
     * @param component the component to count leaves in
     * @return the number of leaves in this component and its sub-components
     */
    private int countLeavesInComponent(BossComponent component) {
        int count = 0;
        if (component.getComponentType() == Status.BOSS_LEAF) {
            count = 1;
        }
        for (BossComponent subComponent : component.getComponents()) {
            count += countLeavesInComponent(subComponent);
        }
        return count;
    }

    /**
     * Processes growth for all existing branches recursively.
     * Each branch has a chance to grow additional components during the growth phase.
     *
     * @param actor the actor performing the growth
     * @param map   the game map
     * @return a string describing all branch growth results
     */
    private String processAllBranchGrowth(Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        List<BossComponent> existingComponents = new ArrayList<>(components);

        for (BossComponent component : existingComponents) {
            if (component.getComponentType() == Status.BOSS_BRANCK) {
                List<BossComponent> subComponentsBeforeGrowth = new ArrayList<>(component.getComponents());
                String growthResult = component.grow(actor, map);

                if (!growthResult.isEmpty()) {
                    result.append(growthResult);
                    updateCountsFromGrowthResult(growthResult);
                }

                String subGrowth = component.processExistingSubComponents(subComponentsBeforeGrowth, actor, map);
                if (!subGrowth.isEmpty()) {
                    result.append(subGrowth);
                    updateCountsFromGrowthResult(subGrowth);
                }
            }
        }

        return result.toString();
    }

    /**
     * Updates the internal component counts based on growth result text.
     * Parses the growth result string to count new branches and leaves created.
     *
     * @param growthResult the string describing growth results
     */
    private void updateCountsFromGrowthResult(String growthResult) {

        int newBranches = 0;
        int newLeaves = 0;

        String[] lines = growthResult.split("\n");
        for (String line : lines) {
            if (line.trim().equals("It grows a Branch...")) {
                newBranches++;
            } else if (line.trim().equals("It grows a Leaf...")) {
                newLeaves++;
            }
        }

        branchCount += newBranches;
        leafCount += newLeaves;
    }

    /**
     * Checks if there is a player in any adjacent location.
     * Used to determine whether to attack or grow.
     *
     * @param map the game map
     * @return true if a player is in an adjacent location, false otherwise
     */
    private boolean isPlayerNearby(GameMap map) {
        Location location = map.locationOf(this);
        for (Exit exit : location.getExits()) {
            Location destination = exit.getDestination();
            if (destination.containsAnActor()) {
                Actor target = destination.getActor();
                if (canAttack(target)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Calculates the accumulated damage from all branches and leaves attached to the boss.
     * Each branch contributes 3 damage points, each leaf contributes 1 damage point.
     * This calculation is recursive, including all sub-components.
     *
     * @return total accumulated damage from all components
     */
    public int calculateAccumulatedDamage() {
        int totalDamage = 0;
        for (BossComponent component : components) {
            totalDamage += calculateComponentDamage(component);
        }
        return totalDamage;
    }

    /**
     * Recursively calculates damage contribution from a component and all its sub-components.
     * Each branch contributes 3 damage, each leaf contributes 1 damage.
     *
     * @param component the component to calculate damage for
     * @return total damage contribution from this component and its sub-components
     */
    private int calculateComponentDamage(BossComponent component) {
        int damage = 0;

        if (component.getComponentType() == Status.BOSS_BRANCK) {
            damage += 3;
        } else if (component.getComponentType() == Status.BOSS_LEAF) {
            damage += 1;
        }

        for (BossComponent subComponent : component.getComponents()) {
            damage += calculateComponentDamage(subComponent);
        }

        return damage;
    }
}


