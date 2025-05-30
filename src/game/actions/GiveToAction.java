package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.FavorabilityNPC;
import game.actors.FavorabilityManager;
import game.actors.FavorabilityDisplay;

public class GiveToAction extends Action {
    private final FavorabilityNPC target;
    private final Item item;
    private final FavorabilityManager favorabilityManager;
    private final FavorabilityDisplay display;

    public GiveToAction(FavorabilityNPC target, Item item, FavorabilityManager favorabilityManager, FavorabilityDisplay display) {
        this.target = target;
        this.item = item;
        this.favorabilityManager = favorabilityManager;
        this.display = display;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        // Remove item from actor's inventory
        actor.removeItemFromInventory(item);
        
        // Calculate and apply favorability change
        int change = favorabilityManager.calculateFavorabilityChange(item);
        target.modifyFavorability(change);
        
        // Set the actor as the last actor to interact with the NPC
        target.setLastActor(actor);
        
        return display.formatGiftResult(target, item, change);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " gives " + item + " to " + target;
    }
} 