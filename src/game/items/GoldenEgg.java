package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.HatchingCondition;

/**
 * {@code GoldenEgg} is a special type of {@link Egg} that can be consumed by Farmer {@link Actor} for benefits.
 * <p>
 * Upon consumption, the farmer's stamina is increased by 20. The egg also has a {@link HatchingCondition} set to hatch into
 * a {@link game.creatures.GoldenBeetle}, but it will not hatch automatically as the hatching turns are set to {@code -1}.
 * </p>
 *
 * Created by:
 * @author Najah Zumana
 * Modified by:
 * @author Yang Derun
 */
public class GoldenEgg extends Egg {
    /**
     * Constructor for {@code GoldenEgg}.
     * Initializes the egg with:
     * <ul>
     *     <li>Name: "Golden Egg"</li>
     *     <li>Display character: '0'</li>
     *     <li>Portable: true</li>
     *     <li>Hatching condition: Never hatches automatically but can hatch under special conditions into a {@link game.creatures.GoldenBeetle}.</li>
     * </ul>
     *
     * @author Najah Tasfia Zumana
     */
    public GoldenEgg() {
        super("Golden Egg", '0', true, new HatchingCondition(-1, EggType.GOLDEN_BEETLE));
    }

    /**
     * Allows an actor to consume the {@code GoldenEgg} if the egg is in the actor's inventory.
     * <p>
     * On consumption:
     * <ul>
     *     <li>Actor's stamina is increased by 20.</li>
     *     <li>The egg is removed from the actor's inventory.</li>
     * </ul>
     *
     * @param actor    The actor attempting to consume the egg.
     * @param location The current location of the actor.
     * @return A string describing the result of the consumption.
     */
    @Override
    public String canConsume(Actor actor, Location location) {
        if(ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            actor.removeItemFromInventory(this);
            return actor + " consumes Golden Egg, stamina increased by 20.";
        }
        return actor + " cannot consume Golden Egg";
    }
}
