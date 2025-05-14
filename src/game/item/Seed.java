package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.action.PlantAction;
import game.action.Plantable;
import game.actors.Status;

public class Seed extends Item implements Plantable {
    private final String name;
    private final char displayChar;
    private final boolean portable;
    private final int staminaCost;
    private final int healthCost;
    private final Ground plantType;

    public Seed(String name, char displayChar, Ground plantType, int staminaCost, int healthCost) {
        super(name, displayChar, true);
        this.name = name;
        this.displayChar = displayChar;
        this.portable = true;
        this.plantType = plantType;
        this.staminaCost = staminaCost;
        this.healthCost = healthCost;
    }

    @Override
    public void plant(Location location, Actor actor) {
        location.setGround(plantType);

        if (healthCost > 0) {
            actor.hurt(healthCost);
        }
        actor.modifyAttribute(BaseActorAttributes.STAMINA,
                ActorAttributeOperations.DECREASE, staminaCost);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        actionList.add(new PlantAction(this));
        return actionList;
    }

//    public static Seed createBloodroseSeed() {
//        return new Seed("Bloodrose Seed", '*', new Bloodrose(), 75, 5);
//    }
//
//    public static Seed createInheritreeSeed() {
//        return new Seed("Inheritree Seed", '*', new Inheritree(), 25, 0);
//    }
}
