package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.HatchingConditionManager;
import game.actors.Status;
import game.creatures.OmenSheep;

/**
 * {@code OmenSheepEgg} is a special type of {@link Egg} that can either hatch into an {@link game.creatures.OmenSheep}
 * after 3 turns or when near different types of ground, or be consumed by an {@link Actor} for health benefits.
 * <p>
 * When consumed by an actor, the actor's maximum health is increased by 10.
 * The egg is also removed from the actor's inventory after consumption.
 * </p>
 *
 * @author Yang Derun, Li Wanyue
 */
public class OmenSheepEgg extends Egg {

    /**
     * Constructor for {@code OmenSheepEgg}.
     * Initializes the egg with:
     * <ul>
     *     <li>Name: "Omen Sheep Egg"</li>
     *     <li>Display character: '0'</li>
     *     <li>Portable: true</li>
     *     <li>Hatching conditions:
     *          <ul>
     *              <li>Hatches after 3 turns if not near any special ground.</li>
     *              <li>Hatches near grace ground as a regular Omen Sheep.</li>
     *              <li>Hatches near cursed ground as a stronger "Cursed" Omen Sheep.</li>
     *          </ul>
     *     </li>
     * </ul>
     */
    public OmenSheepEgg(boolean randomBehaviour) {
        super("Omen Sheep Egg", '0', true, createHatchingConditionManager(randomBehaviour),randomBehaviour);
        this.addCapability(Status.TRADABLE);

    }

    /**
     * Creates and configures a HatchingConditionManager for the Omen Sheep Egg.
     *
     * @return a configured HatchingConditionManager
     */
    private static HatchingConditionManager createHatchingConditionManager(boolean randomBehaviour) {
        HatchingConditionManager manager = new HatchingConditionManager();

        // Regular Omen Sheep near grace ground
        manager.addEnvironmentCondition(Status.GRACE_ENTITIES, location -> {
            OmenSheep sheep = new OmenSheep("Omen Sheep", 'm', 75, 15,randomBehaviour);
            location.addActor(sheep);
        });


        // Add time-based spawner for default hatching after 3 turns
        manager.addTimeCondition(3, location -> {
            OmenSheep sheep = new OmenSheep("Omen Sheep", 'm', 75, 15,randomBehaviour);
            location.addActor(sheep);
        });

        return manager;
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
