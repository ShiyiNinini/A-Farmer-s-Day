package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.Favorability;
import game.actions.FavorabilityDisplay;
import game.actions.FavorabilityManager;
import game.actions.GiveToAction;

public abstract class FavorabilityNPC extends NPC implements Favorability {
    private static final int MAX_FAVORABILITY = 100;
    private static final int MIN_FAVORABILITY = -100;
    private static final int REWARD_AMOUNT = 10;
    private static final int REWARD_THRESHOLD = 50;

    private int favorability;
    private final FavorabilityManager favorabilityManager;
    private final FavorabilityDisplay display;
    private Actor lastActor;

    public FavorabilityNPC(String name, char displayChar, int hitPoints,boolean randomBehaviour) {
        super(name, displayChar, hitPoints,randomBehaviour);
        this.favorability = 0;
        this.favorabilityManager = new FavorabilityManager();
        this.display = new FavorabilityDisplay();
    }

    @Override
    public int getFavorability() {
        return favorability;
    }

    @Override
    public void modifyFavorability(int amount) {
        int newFavorability = favorability + amount;
        if (newFavorability > MAX_FAVORABILITY) {
            favorability = MAX_FAVORABILITY;
        } else if (newFavorability < MIN_FAVORABILITY) {
            favorability = MIN_FAVORABILITY;
        } else {
            favorability = newFavorability;
        }
    }

    @Override
    public boolean isMaxFavorability() {
        return favorability >= MAX_FAVORABILITY;
    }

    @Override
    public boolean isMinFavorability() {
        return favorability <= MIN_FAVORABILITY;
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Check if favorability is high enough to give reward
        if (favorability > REWARD_THRESHOLD && lastActor != null) {
            lastActor.addBalance(REWARD_AMOUNT);
            display.println(lastActor + " received " + REWARD_AMOUNT + " runes from " + this);
        }
        return super.playTurn(actions, lastAction, map, display);
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        
        // Add give action for each tradable item in the actor's inventory
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Status.TRADABLE)) {
                actions.add(new GiveToAction(this, item, favorabilityManager, display));
            }
        }
        
        return actions;
    }

    public void setLastActor(Actor actor) {
        this.lastActor = actor;
    }

    public Actor getLastActor() {
        return lastActor;
    }

    @Override
    public String toString() {
        return super.toString() + " " + display.formatFavorabilityDisplay(this);
    }
} 