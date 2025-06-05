package game.actions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * A class that manages monologues for NPCs.
 * This class provides a simple way to store and retrieve random monologues.
 * @author Wanyue Li
 */
public class Monologue {
    private final List<String> baseMonologues;
    private final Map<String, String> conditionalMonologues;
    private final Random random;

    /**
     * Constructor for Monologue.
     */
    public Monologue() {
        this.baseMonologues = new ArrayList<>();
        this.conditionalMonologues = new HashMap<>();
        this.random = new Random();
    }

    /**
     * Adds a base monologue to the list.
     *
     * @param monologue the monologue to add
     */
    public void addBaseMonologue(String monologue) {
        baseMonologues.add(monologue);
    }

    /**
     * Adds a conditional monologue to the list.
     *
     * @param condition the condition for the monologue
     * @param monologue the monologue to add
     */
    public void addConditionalMonologue(String condition, String monologue) {
        conditionalMonologues.put(condition, monologue);
    }

    /**
     * Gets a conditional monologue by its condition.
     *
     * @param condition the condition to get the monologue for
     * @return the monologue for the given condition, or null if not found
     */
    public String getConditionalMonologue(String condition) {
        return conditionalMonologues.get(condition);
    }

    /**
     * Gets a random monologue from the base monologues.
     * This method is kept for compatibility with the Speakable interface.
     *
     * @param actor the actor to get the monologue for
     * @param map the game map
     * @return a random monologue
     */
    public String getRandomMonologue(Actor actor, GameMap map) {
        if (baseMonologues.isEmpty()) {
            return "...";
        }
        return baseMonologues.get(random.nextInt(baseMonologues.size()));
    }
} 
