package game.creature;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.GoldenEgg;
import game.action.Ability;
import game.action.GameTime;

public class GoldenBeetle extends Creature implements Reproducible {
    protected GameTime gameTime;
    private int eggCycleCounter = 0; // To track the number of turns

    /**
     * Constructor for the GoldenBeetle class.
     *
     * @param name        the name of the GoldenBeetle
     * @param displayChar the character that will represent the GoldenBeetle in the display
     * @param hitPoints   the GoldenBeetle's starting hit points
     */
    public GoldenBeetle(String name, char displayChar, int hitPoints, int maxTime) {
        super(name, displayChar, hitPoints);
        this.addCapability(Edible.EDIBLE);
        this.gameTime = new GameTime(maxTime);
        this.addCapability(Ability.IMMUNE);
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Increment turn counter
        eggCycleCounter++;

        // Every 5 turns, produce an egg
        if (eggCycleCounter % 5 == 0) {
            // Produce Golden Egg every 5 turns
            GoldenEgg goldenEgg = (GoldenEgg) produceEgg();
            map.addActor(goldenEgg, map.at(getX(), getY())); // Place the Golden Egg at the GoldenBeetle's location
            display.println("The Golden Beetle has produced a Golden Egg!");
        }

        // Continue with normal turn actions
        if (gameTime.turnTimer(this, map)){
            return new DoNothingAction();
        }

        return super.playTurn(actions, lastAction, map, display);
    }

    private int getY() {
        return getY();
    }

    private int getX() {
        return getX();
    }

    @Override
    public Egg produceEgg() {
        // Produce a Golden Egg
        GoldenEgg goldenEgg = new GoldenEgg("GoldenEgg",'0',true);
        return goldenEgg;
    }
}

