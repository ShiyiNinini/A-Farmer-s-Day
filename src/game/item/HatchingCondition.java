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
    private String eggType;

    public HatchingCondition(String eggType, int hatchAfterTurns) {
        this.eggType = eggType;
        this.hatchAfterTurns = hatchAfterTurns;
    }

    public void tick(Location currentLocation, Egg egg) {
        Actor actor = currentLocation.getActor();
        if (actor != null && actor.hasCapability(Status.FARMER)) {
            return;
        }

        if (eggType.equals("GoldenEgg")) {
            for (Exit exit : currentLocation.getExits()) {
                Location surrounding = exit.getDestination();
                if (surrounding.getGround().hasCapability(Status.CURSED_ENTITIES) && !surrounding.containsAnActor()) {
                    GoldenBeetle beetle = new GoldenBeetle("Golden Beetle", 'b', 25);
                    surrounding.addActor(beetle);
                    currentLocation.removeItem(egg);
                    return;
                }
            }
        } else if (eggType.equals("OmenSheepEgg")) {
            if (!currentLocation.containsAnActor()) {
                turnCount++;
                if (turnCount >= hatchAfterTurns) {
                    OmenSheep sheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                    currentLocation.addActor(sheep);
                    currentLocation.removeItem(egg);
                }
            }
        }
    }
}