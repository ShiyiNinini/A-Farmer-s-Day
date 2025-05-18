package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.HatchingConditionManager;
import game.actors.Status;
import game.creatures.GoldenBeetle;

/**
 * {@code GoldenEgg} is a special type of {@link Egg} that can be consumed by Farmer {@link Actor} for benefits.
 * <p>
 * Upon consumption, the farmer's stamina is increased by 20. The egg can hatch into
 * different variants of {@link game.creatures.GoldenBeetle} depending on the surrounding ground type.
 * </p>
 *
 * Created by:
 * @author Najah Zumana
 * Modified by:
 * @author Yang Derun
 * @author Yang Fucheng
 */
public class GoldenEgg extends Egg {
    /**
     * Constructor for {@code GoldenEgg}.
     * Initializes the egg with:
     * <ul>
     *     <li>Name: "Golden Egg"</li>
     *     <li>Display character: '0'</li>
     *     <li>Portable: true</li>
     *     <li>Hatching conditions: Different variants of Golden Beetle based on surrounding ground</li>
     * </ul>
     */
    public GoldenEgg() {
        super("Golden Egg", '0', true, createHatchingConditionManager());
    }

    /**
     * Creates and configures a HatchingConditionManager for the Golden Egg.
     *
     * @return a configured HatchingConditionManager
     */
    private static HatchingConditionManager createHatchingConditionManager() {
        HatchingConditionManager manager = new HatchingConditionManager();

        // Add environment-based spawners for different ground types

        // Regular Golden Beetle near cursed ground
        manager.addEnvironmentCondition(Status.CURSED_ENTITIES, location -> {
            GoldenBeetle beetle = new GoldenBeetle("Golden Beetle", 'b', 25);
            location.addActor(beetle);
        });

        // Blessed variant near grace ground
        manager.addEnvironmentCondition(Status.GRACE_ENTITIES, location -> {
            GoldenBeetle blessedBeetle = new GoldenBeetle("Golden Beetle", 'b', 25);
            location.addActor(blessedBeetle);
        });

        return manager;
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
