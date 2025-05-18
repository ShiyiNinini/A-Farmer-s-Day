package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.actions.AttackAction;
import game.actors.Status;

import java.util.List;
import java.util.Random;

/**
 * Class representing items that can be used as a weapon.
 * @author Adrian Kristanto
 */
public class WeaponItem extends Item implements Weapon {
    private static final float DEFAULT_DAMAGE_MULTIPLIER = 1.0f;
    private int damage;
    private int hitRate;
    private final String verb;
    private float damageMultiplier;
    private int quantity;

    /**
     * Constructor.
     *
     * @param name        name of the item
     * @param displayChar character to use for display when item is on the ground
     * @param damage      amount of damage this weapon does
     * @param verb        verb to use for this weapon, e.g. "hits", "zaps"
     * @param hitRate     the probability/chance to hit the target.
     */
    public WeaponItem(String name, char displayChar, int damage, String verb, int hitRate) {
        super(name, displayChar, true);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        this.damageMultiplier = DEFAULT_DAMAGE_MULTIPLIER;
        this.quantity = 1;
    }

    /**
     * Performs an attack on a target actor.
     * The attack may miss based on the weapon's hit rate.
     * If it hits, it deals damage to the target.
     *
     * @param attacker the actor performing the attack
     * @param target   the actor being attacked
     * @param map      the game map
     * @return a string describing the result of the attack
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) < this.hitRate)) {
            return attacker + " misses " + target + ".";
        }

        if (!attacker.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            return attacker + " cannot attack " + target + ".";
        }

        target.hurt(Math.round(damage * damageMultiplier));

        return String.format("%s %s %s for %d damage", attacker, verb, target, damage);
    }

    /**
     * Returns a collection of allowable actions for this weapon item.
     * This method determines what actions are available to actors who can interact with the weapon.
     *
     * @param otherActor The actor to be attack
     * @param location The location of the attack
     * @return A collection of Actions that can be performed on this weapon
     *
     * @author Shiyi Ni
     */
    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = super.allowableActions(otherActor, location);

        if (location.containsAnActor()){
            actions.add(new AttackAction(otherActor, location.toString(), this));
        }

        return actions;
    }

    /**
     * Returns the current quantity of this weapon in the inventory.
     *
     * @return the quantity of this weapon
     * @author Shiyi Ni
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Increases the quantity of this weapon by the specified amount.
     *
     * @param amount the amount to increase the quantity by
     * @author Shiyi Ni
     */
    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    /**
     * Returns a string representation of this weapon, including its name and quantity.
     *
     * @return a string describing this weapon and its quantity
     * @author Shiyi Ni
     */
    @Override
    public String toString() {
        return super.toString() + " x" + this.getQuantity();
    }

    /**
     * Ensures that only one instance of each weapon type exists in the actor's inventory by merging quantities.
     * This method checks the actor's inventory for other WeaponItem instances of the same class (excluding itself).
     *
     * @param currentLocation the current location of the actor (not used in merging logic, but required by engine)
     * @param actor the actor whose inventory is being checked and potentially updated
     * @author Shiyi Ni
     */
    @Override
    public void tick(Location currentLocation, Actor actor) {
        List<Item> inventory = actor.getItemInventory();
        boolean foundSameWeapon = false;

        for (Item item : inventory) {
            if (item != this && item.getClass().equals(this.getClass())) {
                ((WeaponItem) item).increaseQuantity(1);
                foundSameWeapon = true;
                break;
            }
        }

        if (!foundSameWeapon && !inventory.contains(this)) {
            actor.addItemToInventory(this);
        }
        super.tick(currentLocation, actor);
    }

}
