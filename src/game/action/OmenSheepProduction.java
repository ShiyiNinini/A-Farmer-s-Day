package game.action;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.item.OmenSheepEgg;

public class OmenSheepProduction implements ProduceAbility{
    private int turnCount= 0;
    private final int maxTurnCount = 7;

    @Override
    public boolean offSpring(Actor actor, Location location) {
        turnCount++;
        if(turnCount >= maxTurnCount){
            turnCount = 0;
            return true;
        }
        return false;
    }

    @Override
    public String canProduction(Actor actor, Location location) {
        if(this.offSpring(actor, location)){
            OmenSheepEgg omenSheepEgg = new OmenSheepEgg();
            location.addItem(omenSheepEgg);
            return actor + " laid an Omen Sheep egg.";
        }
        return actor + " is not ready to lay an egg yet.";
    }
}
