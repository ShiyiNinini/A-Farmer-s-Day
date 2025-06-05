package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.creatures.BedOfChaos;

import java.util.Random;

/**
 * Specialized intrinsic weapon for the Bed of Chaos boss creature.
 * This weapon implements a dynamic damage system that scales with the boss's growth,
 * where the total damage increases based on the number and type of components
 * (branches and leaves) that the Bed of Chaos has developed.
 *
 * Damage calculation:
 * - Base damage: 25 points (fixed)
 * - Component damage: Variable based on grown components
 *   - Each Branch contributes +3 damage
 *   - Each Leaf contributes +1 damage
 * - Total damage = Base damage + Accumulated component damage
 *
 * Attack characteristics:
 * - Hit rate: 75% accuracy
 * - Verb: "strikes" (for combat messages)
 * - Damage scales dynamically as the boss grows stronger
 *
 * This weapon creates a progressive difficulty curve where the Bed of Chaos becomes
 * increasingly dangerous as it develops more components, encouraging players to
 * engage with the boss aggressively rather than allowing it to grow unchecked.
 * The scaling damage system ensures that prolonged battles favor the boss.
 *
 * @author Yang Derun
 * @see IntrinsicWeapon
 * @see BedOfChaos
 */
public class BossWeapons extends IntrinsicWeapon {

    /**
     * Reference to the Bed of Chaos boss that owns this weapon.
     * Used to calculate accumulated damage from the boss's grown components.
     */
    private BedOfChaos bedOfChaos;

    /**
     * Constructor for the Bed of Chaos's specialized weapon.
     * Initializes the weapon with base stats and establishes the connection
     * to the boss for dynamic damage calculation.
     *
     * Initial weapon stats:
     * - Base damage: 25 points
     * - Attack verb: "strikes"
     * - Hit rate: 75%
     *
     * @param bedOfChaos the Bed of Chaos boss that will wield this weapon
     */
    public BossWeapons(BedOfChaos bedOfChaos) {
        super(25, "strikes", 75);
        this.bedOfChaos = bedOfChaos;
    }

    /**
     * Executes an attack with this weapon, applying dynamic damage calculation.
     * The attack first checks for hit success based on the weapon's hit rate,
     * then calculates total damage including component bonuses, and finally
     * applies the damage to the target.
     *
     * Attack process:
     * 1. Roll for hit success using the weapon's hit rate (75%)
     * 2. If miss, return miss message without applying damage
     * 3. If hit, calculate total damage (base + component bonuses)
     * 4. Apply damage to the target
     * 5. Return formatted attack result message
     *
     * @param attacker the actor performing the attack (should be the Bed of Chaos)
     * @param target   the actor being attacked
     * @param map      the game map where the attack is taking place
     * @return a string describing the attack result (hit with damage or miss)
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        int totalDamage = calculateTotalDamage();

        target.hurt(totalDamage);

        return String.format("%s %s %s for %d damage", attacker, verb, target, totalDamage);
    }

    /**
     * Calculates the total damage for this weapon based on base damage plus
     * accumulated damage from all components attached to the Bed of Chaos boss.
     *
     * Damage breakdown:
     * - Base damage: 25 points (weapon's intrinsic damage)
     * - Component damage: Variable based on boss growth
     *   - Each Branch: +3 damage points
     *   - Each Leaf: +1 damage point
     *
     * This calculation includes all components recursively, so branches that
     * have grown sub-components will contribute the damage from all their
     * sub-components as well.
     *
     * @return the total damage points this weapon will deal on a successful hit
     */
    private int calculateTotalDamage() {
        int baseDamage = this.damage; // 25
        int accumulatedDamage = bedOfChaos.calculateAccumulatedDamage();
        return baseDamage + accumulatedDamage;
    }
}