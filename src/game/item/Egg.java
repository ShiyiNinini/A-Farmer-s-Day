package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.HatchConditions;
import game.action.ConsumeAbility;
import game.action.ConsumeAction;
import game.actors.Status;
public class Egg extends Item implements ConsumeAbility {
    private boolean pickedUp;
    private int turnCount = 0;
    private final int maxTurnCount = 3;
    private final char displayChar;
    private final boolean portable;

    public Egg(String name, char displayChar, boolean portable) {
        super(name, '0', portable);
        this.pickedUp = false;
        this.displayChar = displayChar;
        this.portable = portable;
    }

    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        pickedUp = true;
        PickUpAction pickUpAction = new PickUpAction(this);
        return pickUpAction;
    }

    @Override
    public void tick(Location currentLocation) {
        if (pickedUp) {
            return;
        }
        if (currentLocation != null) {
            turnCount++;

            // Use HatchConditions class to check for hatching condition
            HatchConditions hatchConditions = new HatchConditions(currentLocation);
            if (turnCount >= maxTurnCount || hatchConditions.shouldHatch()) {
                hatchConditions.hatch();
                currentLocation.removeItem(this);
            }
        }
    }

    @Override
    public void tick(Location currentLocation, Actor holder) {
        turnCount = 0; // Reset turn count when the egg is picked up
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return actions;
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.hasCapability(Status.FARMER) && actor.getItemInventory().contains(this);
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        return actor + " consumes egg.";
    }
}


/*
public abstract class Egg extends Item implements ConsumeAbility {

    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
/*
    public Egg(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        return actor.getItemInventory().contains(this);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actions = new ActionList();
        actions.add(new ConsumeAction(this));
        return super.allowableActions(owner, map);
    }

}

 */
