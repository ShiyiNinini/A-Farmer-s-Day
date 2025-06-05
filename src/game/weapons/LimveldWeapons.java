package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.creatures.BedOfChaos;

import java.util.Random;

public class LimveldWeapons extends IntrinsicWeapon {

    private BedOfChaos bedOfChaos;

    public LimveldWeapons(BedOfChaos bedOfChaos) {
        super(25, "strikes", 75);
        this.bedOfChaos = bedOfChaos;
    }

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
     * Calculates the total damage based on base damage plus accumulated damage from all components
     * Each branch adds 3 damage, each leaf adds 1 damage
     * @return total damage points
     */
    private int calculateTotalDamage() {
        int baseDamage = this.damage; // 25
        int accumulatedDamage = bedOfChaos.calculateAccumulatedDamage();
        return baseDamage + accumulatedDamage;
    }
}
