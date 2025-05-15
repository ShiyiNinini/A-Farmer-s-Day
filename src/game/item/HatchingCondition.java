package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import game.actors.Status;
import game.creature.GoldenBeetle;
import game.creature.OmenSheep;

public class HatchingCondition {
    private int turnCount = 0;
    private int hatchAfterTurns = -1;
//    private Status requiredGroundType;
    private EggType eggType;


    public HatchingCondition(int hatchAfterTurns, EggType eggType) {
//        this.requiredGroundType = requiredGroundType;
        this.hatchAfterTurns = hatchAfterTurns;
        this.eggType = eggType;
    }

    public void tick(Location currentLocation, Egg egg) {
        Actor actor = currentLocation.getActor();
        if (actor != null && actor.hasCapability(Status.FARMER)) {
            return;
        }

        // Check surrounding locations for the required ground type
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

        // If no suitable location found, handle timed hatching for OmenSheep egg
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