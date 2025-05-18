package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.PlantAction;
import game.actions.Plantable;
import game.lands.LandStatus;

/**
 * An abstract base class for all seed types in the game.
 * Seeds can be planted to create various types of ground.
 * @author Yang Derun
 */
public class Seed extends Item implements Plantable {
    private final int staminaCost;
    private final int healthCost;
    private final Ground plantType;

    public Seed(String name, char displayChar, Ground plantType, int staminaCost, int healthCost) {
        super(name, displayChar, true);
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

        actor.removeItemFromInventory(this);

        actor.modifyAttribute(BaseActorAttributes.STAMINA,
                ActorAttributeOperations.DECREASE, staminaCost);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        Location actorLocation = map.locationOf(owner);
        
        // Only add plant action if not on blight ground
        if (actorLocation.getGround().hasCapability(LandStatus.SOIL)) {
            actionList.add(new PlantAction(this));
        }
        return actionList;
    }


}
