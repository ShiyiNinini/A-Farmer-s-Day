package game;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.Exit;
import game.actors.Status;
import game.creature.GoldenBeetle;
import game.creature.OmenSheep;

public class HatchConditions {
    private Location currentLocation;
    private int turnCount = 0;
    private static final int MAX_TURN_COUNT = 3;

    public HatchConditions(Location currentLocation) {
        this.currentLocation = currentLocation;
    }

    public boolean shouldHatch() {
        // Check if hatching conditions are met (based on surrounding entities or turn count)
        for (Exit exit : currentLocation.getExits()) {
            Location surroundingLocation = exit.getDestination();
            if (surroundingLocation.getGround().hasCapability(Status.CURSED_ENTITIES) || turnCount >= MAX_TURN_COUNT) {
                return true;
            }
        }
        return false;
    }

    public void hatch() {
        for (Exit exit : currentLocation.getExits()) {
            Location surroundingLocation = exit.getDestination();
            if (surroundingLocation.getGround().hasCapability(Status.CURSED_ENTITIES)) {
                GoldenBeetle newBeetle = new GoldenBeetle("Golden Beetle", 'b', 25);
                surroundingLocation.addActor(newBeetle);
                break;
            } else if (surroundingLocation.getGround().hasCapability(Status.GRACE_ENTITIES)) {
                OmenSheep newSheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                surroundingLocation.addActor(newSheep);
                break;
            }
        }
    }
}
