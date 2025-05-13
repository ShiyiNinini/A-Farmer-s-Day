package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.ConsumeAbility;
import game.action.ConsumeAction;
import game.actors.Status;

public abstract class Egg extends Item implements ConsumeAbility {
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
    public  void tick(Location currentLocation) {
        if (pickedUp) {
            return;
        }
        if (currentLocation != null) {
            turnCount++;

            // Hatch condition: Based on either turn count or surrounding cursed entities
            if (turnCount >= maxTurnCount || shouldHatchBasedOnSurroundings(currentLocation)) {
                hatch(currentLocation);
            }
        }

    }


    public void tick(Location currentLocation, Actor holder) {
        turnCount = 0; // Reset turn count when the egg is picked up
    }


    // Abstract method to hatch - will be overridden by subclasses
    protected abstract void hatch(Location currentLocation);

    // Abstract method to check if hatching should occur based on surroundings (for GoldenEgg or others)
    protected abstract boolean shouldHatchBasedOnSurroundings(Location currentLocation);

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
        // Override this method in subclasses
        return actor + " consumes egg.";
    }



}

