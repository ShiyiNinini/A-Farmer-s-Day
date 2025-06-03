package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.plants.FruitTree;
import game.plants.Pickable;

/**
 * An action that allows an actor to harvest fruit from a tree.
 * This action delegates the actual harvesting or chopping logic to the {@link Pickable}
 * interface, which is typically implemented by fruit-bearing trees. The action can
 * represent either harvesting fruit (if available) or chopping down the tree with an axe.
 *
 * @author Shiyi Ni
 */
public class CropAction extends Action {

    private Pickable pickable;
    private boolean isChoppingWithAxe;

    /**
     * Constructs a CropAction for the specified pickable entity.
     *
     * @param pickable The fruit tree or pickable entity to be harvested or chopped
     * @param isChoppingWithAxe True if the action is chopping with an axe, false if harvesting fruit
     */
    public CropAction(FruitTree pickable, boolean isChoppingWithAxe) {
        this.pickable = pickable;
        this.isChoppingWithAxe = isChoppingWithAxe;
    }

    /**
     * Executes the crop action, harvesting or chopping the pickable entity.
     *
     * @param actor The actor performing the action
     * @param map The game map where the action occurs
     * @return A string describing the result of the crop action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return pickable.crop(actor, map);
    }

    /**
     * Returns a description of this action for display in the menu.
     *
     * @param actor The actor performing the action
     * @return A string describing the action for the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        if (isChoppingWithAxe) {
            return actor + " chops down the " + pickable + " with an axe";
        } else {
            return actor + " chops down the " + pickable + " and gets its fruit";
        }
    }
}