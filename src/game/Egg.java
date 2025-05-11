package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

public abstract class Egg extends Item implements Hatch {
    /***
     * Constructor.
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Egg(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }
    @Override
    public void tick(Location currentLocation, Actor actor) {
        // No specific behavior for ticking while being carried.
    }

    @Override
    public void tick(Location currentLocation) {
        // No specific behavior for ticking while on the ground.
    }



    /**
     * Return the display character for the Egg (usually a symbol that represents the Egg in the game world).
     * The character is determined by the Egg's constructor.
     *
     * @return the character that represents this Egg in the game world.
     */
    @Override
    public char getDisplayChar() {
        return super.getDisplayChar();  // Inherited from Item class
    }


    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        // Since Egg is portable, allow it to be picked up
        return new PickUpAction(this);
    }

    @Override
    public DropAction getDropAction(Actor actor) {
        // Return a DropAction to allow the egg to be dropped
        return new DropAction(this);
    }

    @Override
    public void togglePortability() {
        // As this is an abstract class, you can add any specific logic for portability if needed
        System.out.println("Egg is portable.");
    }

    @Override
    public ActionList allowableActions(Location location) {

        // Allowable actions for Egg on the ground can be customized
        return new ActionList();
    }



    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        // Allowable actions for Egg when carried by an actor can be customized
        return new ActionList();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        // Allowable actions when Egg interacts with other actors
        return new ActionList();
    }
    @Override
    public void hatch(Location currentLocation){}


}
