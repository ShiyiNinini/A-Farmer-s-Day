package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import game.actors.Status;
import game.creatures.GoldenBeetle;
import game.creatures.OmenSheep;

/**
 * {@code HatchingCondition} is responsible for handling the hatching logic of an {@link Egg}.
 * <p>
 * Depending on the {@link EggType}, the egg can hatch when:
 * <ul>
 *     <li>It is near specific ground types (e.g., CURSED_ENTITIES or GRACE_ENTITIES) with no actor present.</li>
 *     <li>For certain egg types like {@code OMEN_SHEEP}, it can also hatch after a certain number of turns have passed.</li>
 * </ul>
 * If the egg is picked up by  Actor Farmer {@code FARMER} , hatching will be prevented for that tick.
 * </p>
 *
 * Created by:
 * @author Najah Zumana
 * Modified by:
 * @author Yang Derun
 */

public class HatchingCondition {
    /**
     * Counter to track how many turns the egg has been on the ground.
     */
    private int turnCount = 0;
    /**
     * Number of turns after which the egg should hatch (only applies to certain egg types like OmenSheep Egg).
     * If negative, hatching by turns is disabled.
     */
    private int hatchAfterTurns = -1;
    /**
     * The type of the egg, which determines the creature that will hatch.
     */
    private EggType eggType;


    /**
     * Constructor to initialize the hatching condition.
     *
     * @param hatchAfterTurns number of turns after which the egg should hatch (if applicable)
     * @param eggType         the type of the egg, determining what will hatch
     */
    public HatchingCondition(int hatchAfterTurns, EggType eggType) {
        this.hatchAfterTurns = hatchAfterTurns;
        this.eggType = eggType;
    }

    /**
     * Called every game tick to trigger the egg's hatching process.
     * <p>
     * The egg will check surrounding locations for specific ground capabilities.
     * If conditions are met and the surrounding location is unoccupied, the corresponding creature is spawned.
     * For {@code OMEN_SHEEP} eggs, the egg will also hatch after the configured number of turns if no actor is present.
     * </p>
     *
     * @param currentLocation the current location of the egg
     * @param egg             the egg item being monitored
     */
    public void tick(Location currentLocation, Egg egg) {
        Actor actor = currentLocation.getActor();
        if (actor != null && actor.hasCapability(Status.FARMER)) {
            // Prevent hatching if a Farmer is present at the current location
            return;
        }

        // Check surrounding tiles for hatching conditions
        for (Exit exit : currentLocation.getExits()) {
            Location surrounding = exit.getDestination();

            switch (eggType) {
                case GOLDEN_BEETLE:
                    if (surrounding.getGround().hasCapability(Status.CURSED_ENTITIES) && !surrounding.containsAnActor()) {
                        GoldenBeetle beetle = new GoldenBeetle("Golden Beetle", 'b', 25);
                        surrounding.addActor(beetle);
                        currentLocation.removeItem(egg);
                        return;
                    }
                    break;

                case OMEN_SHEEP:
                    if (surrounding.getGround().hasCapability(Status.GRACE_ENTITIES) && !surrounding.containsAnActor()) {
                        OmenSheep sheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                        surrounding.addActor(sheep);
                        currentLocation.removeItem(egg);
                        return;
                    }
                    break;
            }
        }

        // Special condition: OMEN_SHEEP hatches after specific turns if not near GRACE_ENTITIES
        if (eggType == EggType.OMEN_SHEEP && hatchAfterTurns > 0) {
            turnCount++;
            if (turnCount >= hatchAfterTurns && !currentLocation.containsAnActor()) {
                OmenSheep sheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                currentLocation.addActor(sheep);
                currentLocation.removeItem(egg);
            }
        }
    }
}