package game.item;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.action.PlantAction;
import game.action.Plantable;

/**
 * An abstract base class for all seed types in the game.
 * Seeds can be planted to create various types of ground.
 */
public abstract class Seed extends Item implements Plantable {

    /**
     * Constructor for Seed.
     *
     * @param name the name of the seed
     * @param displayChar the character to display for this seed
     * @param portable whether this seed can be picked up
     */
    public Seed(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Returns a list of actions that can be performed with this seed.
     * Adds the ability to plant the seed.
     *
     * @param owner the actor who owns this seed
     * @param map the game map
     * @return a list of actions that can be performed
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map){
        ActionList actionList = new ActionList();
        actionList.add(new PlantAction(this));
        return actionList;
    }

    /**
     * Abstract method to be implemented by subclasses.
     * Defines what happens when the seed is planted.
     *
     * @param location the location where the seed will be planted
     * @param actor the actor planting the seed
     */
    @Override
    public abstract void plant(Location location, Actor actor);
}
