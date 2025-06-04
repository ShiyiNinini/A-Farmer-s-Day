package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.IntrinsicWeapon;
import game.creatures.Limveld;

import java.util.Random;

public class LimveldWeapons extends IntrinsicWeapon {

    private Limveld limveld;

    public LimveldWeapons(Limveld limveld) {
        super(25, "strikes", 75);
        this.limveld = limveld;
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        // Calculate total damage: base damage + accumulated damage from branches and leaves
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
        int accumulatedDamage = limveld.calculateAccumulatedDamage();
        return baseDamage + accumulatedDamage;
    }
}
