package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * A class that manages the game time and turn-based timing system.
 * This class keeps track of the game time and can remove actors when the maximum time is reached.
 *
 * @author Yang Derun
 */
public class GameTime {
    private int maxTime;
    private int gameTime;

    /**
     * Constructor for GameTime.
     *
     * @param maxTime the maximum time limit for the game
     */
    public GameTime(int maxTime) {
        this.maxTime = maxTime;
        this.gameTime = 0;
    }

    /**
     * Sets the game time to a specific value.
     *
     * @param gameTime the new game time value
     */
    public void resetGameTime(int gameTime) {
        this.gameTime = gameTime;
    }

    /**
     * Advances the game time by one turn and checks if the maximum time has been reached.
     * If the maximum time is reached, the actor is removed from the map.
     *
     * @param actor the actor whose turn is being processed
     * @param map the game map where the actor is located
     * @return true if the maximum time has been reached and the actor was removed, false otherwise
     */
    public boolean turnTimer(Actor actor, GameMap map){
        gameTime++;
        if (gameTime >= maxTime){
            map.removeActor(actor);
            return true;
        }
        return false;
    }
}
