package game.item;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.creature.OmenSheep;

public class OmenSheepEgg extends Item {
    private int turnCount = 0;
    private final int maxTurnCount = 3;

    public OmenSheepEgg() {
        super("Omen Sheep Egg", '0', true);
    }

    @Override
    public void tick(Location currentLocation) {
        // Only increment turn count and try to hatch if the egg is on the ground
        if (currentLocation != null) {
            turnCount++;
            if (turnCount >= maxTurnCount) {
                if (!currentLocation.containsAnActor()) {
                    OmenSheep newSheep = new OmenSheep("Omen Sheep", 'm', 75, 15);
                    currentLocation.addActor(newSheep);
                    currentLocation.removeItem(this);
                } else {
                }
            }
        }
    }

    @Override
    public void tick(Location currentLocation, Actor holder) {
        turnCount = 0;
    }
}
