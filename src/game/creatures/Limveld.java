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
 * Behavior:
 * - If a player is adjacent, attacks with 25 damage and 75% accuracy
 * - If no player is nearby, grows stronger (increases health and damage)
 * - Cannot move or wander around
 *
 * @author [Your Name]
 */
public class Limveld extends AttackNPC implements GrowAbility {

    private List<BossComponent> components = new ArrayList<>();
    private Random random = new Random();
    private int leafCount = 0;
    private int branchCount = 0;

    /**
     * Constructor for Limveld boss.
     * Initializes with high health and a powerful intrinsic weapon.
     *
     * @param name        the name of the boss
     * @param displayChar the character to display on the map
     * @param hitPoints   the starting hit points
     */
    public Limveld(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new LimveldWeapons(this));
        this.weapon = this.getIntrinsicWeapon();

        BossComponent.resetIdCounter();
    }

    @Override
    protected boolean canAttack(Actor target) {
        return target.hasCapability(Status.HOSTILE_TO_ENEMY);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        Action attackAction = super.playTurn(actions, lastAction, map, display);

        if (isPlayerNearby(map)) {
            return attackAction;
        }

        return new GrowAction(this);
    }

    @Override
    public String canGrow(Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        int currentLeafCount = countLeavesRecursively();
        if (currentLeafCount > 0) {
            int totalHealing = currentLeafCount * 5;
            actor.heal(totalHealing);
            result.append("Existing ").append(currentLeafCount).append(" leaves heal the boss for ").append(totalHealing).append(" HP.\n");
        }

        String branchGrowthResult = processAllBranchGrowth(actor, map);
        if (!branchGrowthResult.isEmpty()) {
            result.append(branchGrowthResult);
        }

        if (random.nextBoolean()) {
            Branch newBranch = new Branch();
            components.add(newBranch);
            branchCount++;
            result.append("Limveld grows a new ").append(newBranch.getNameWithId()).append(".\n");
        } else {
            Leaf newLeaf = new Leaf();
            components.add(newLeaf);
            leafCount++;
            result.append("Limveld grows a new ").append(newLeaf.getNameWithId()).append(".\n");
        }

        return result.toString().trim();
    }

    /**
     * Recursively counts all leaves in the component tree
     */
    private int countLeavesRecursively() {
        int count = 0;
        for (BossComponent component : components) {
            count += countLeavesInComponent(component);
        }
        return count;
    }

    /**
     * Recursively counts leaves in a component and its sub-components
     */
    private int countLeavesInComponent(BossComponent component) {
        int count = 0;
        if (component.getComponentType() == Status.BOSS_BRANCK) {
            count = 1;
        }
        for (BossComponent subComponent : component.getComponents()) {
            count += countLeavesInComponent(subComponent);
        }
        return count;
    }

    /**
     * Processes growth for all branches recursively
     */
    private String processAllBranchGrowth(Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        List<BossComponent> existingComponents = new ArrayList<>(components);

        for (BossComponent component : existingComponents) {
            if (component.getComponentType() == Status.BOSS_BRANCK) {
                List<BossComponent> subComponentsBeforeGrowth = new ArrayList<>(component.getComponents());
                String growthResult = component.grow(actor, map);
                result.append(growthResult).append(".\n");
                if (growthResult.contains("Branch #")) {
                    branchCount++;
                } else if (growthResult.contains("Leaf #")) {
                    leafCount++;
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
     * Updates counts based on growth result text
     */
    private void updateCountsFromGrowthResult(String growthResult) {

        int newBranches = 0;
        int newLeaves = 0;

        String[] words = growthResult.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals("Branch") && i + 1 < words.length && words[i + 1].startsWith("#")) {
                newBranches++;
            } else if (words[i].equals("Leaf") && i + 1 < words.length && words[i + 1].startsWith("#")) {
                newLeaves++;
            }
        }

        branchCount += newBranches;
        leafCount += newLeaves;
    }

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


