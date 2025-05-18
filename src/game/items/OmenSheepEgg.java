package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.HatchingCondition;

/**
 * {@code OmenSheepEgg} is a special type of {@link Egg} that can either hatch into an {@link game.creatures.OmenSheep}
 * after 3 turns, or be consumed by an {@link Actor} for  benefits.
 * <p>
 * When consumed by an actor, the actor's maximum health is increased by 10.
 * The egg is also removed from the actor's inventory after consumption.
 * </p>
 *
 * @author Yang Derun
 */
public class OmenSheepEgg extends Egg {
    /**
     * Constructor for {@code OmenSheepEgg}.
     * Initializes the egg with:
     * <ul>
     *     <li>Name: "Omen Sheep Egg"</li>
     *     <li>Display character: '0'</li>
     *     <li>Portable: true</li>
     *     <li>Hatching condition: Hatches into {@link game.creatures.OmenSheep} after 3 turns.</li>
     * </ul>
     */
    public OmenSheepEgg() {
        super("Omen Sheep Egg", '0', true, new HatchingCondition(3, EggType.OMEN_SHEEP));
    }

    /**
     * Allows an actor to consume the {@code OmenSheepEgg} if the egg is present in the actor's inventory.
     * <p>
     * On consumption:
     * <ul>
     *     <li>Actor's maximum health is increased by 10.</li>
     *     <li>The egg is removed from the actor's inventory.</li>
     * </ul>
     *
     * @param actor    The actor attempting to consume the egg.
     * @param location The current location of the actor.
     * @return A string describing the result of the consumption.
     */
    @Override
    public String canConsume(Actor actor, Location location) {
        if (ifConsume(actor, location)){
            actor.modifyAttributeMaximum(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 10);
            actor.removeItemFromInventory(this);
            return actor + " consume omen sheep egg, so Max HP add 10";
        }
        return actor + " cannot consume Golden Egg";
    }
}
