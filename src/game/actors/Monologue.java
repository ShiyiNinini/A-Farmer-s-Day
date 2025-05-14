package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.*;

/**
 * A class that manages dialogue systems for NPCs in the game.
 * This class handles both basic monologues and conditional monologues that
 * are triggered based on specific game states or conditions.
 * 
 * The class supports two types of monologues:
 * 1. Base monologues: Basic dialogues that can be spoken at any time
 * 2. Conditional monologues: Dialogues that only appear under specific conditions
 * (e.g., low health, low runes, empty inventory, etc.)
 * 
 * @author Wanyue Li
 */
public class Monologue {
    /**
     * List of base monologues that can be spoken at any time.
     */
    private List<String> baseMonologues;

    /**
     * Map of conditional monologues, where the key is the condition name
     * and the value is a list of possible monologues for that condition.
     */
    private Map<String, List<String>> conditionalMonologues;

    /**
     * Constructor for Monologue.
     * Initializes empty collections for both base and conditional monologues.
     */
    public Monologue() {
        this.baseMonologues = new ArrayList<>();
        this.conditionalMonologues = new HashMap<>();
    }

    /**
     * Adds a new base monologue to the collection.
     * These monologues can be spoken regardless of any conditions.
     *
     * @param monologue the monologue text to add
     */
    public void addBaseMonologue(String monologue) {
        baseMonologues.add(monologue);
    }

    /**
     * Adds a new conditional monologue that will only be available
     * when specific conditions are met.
     *
     * @param condition the name of the condition (e.g., "LOW_HEALTH", "LOW_RUNES")
     * @param monologue the monologue text to add for this condition
     */
    public void addConditionalMonologue(String condition, String monologue) {
        conditionalMonologues.computeIfAbsent(condition, k -> new ArrayList<>()).add(monologue);
    }

    /**
     * Returns a random monologue based on the current game state.
     * This method checks various conditions and includes appropriate conditional
     * monologues in the selection pool along with base monologues.
     * 
     * Conditions checked include:
     * - LOW_HEALTH: Actor's health below 50
     * - LOW_RUNES: Actor's balance below 500
     * - EMPTY_INVENTORY: Actor has no items
     * - SURROUND_CURSE: Actor is surrounded by cursed entities
     *
     * @param actor the actor speaking the monologue
     * @param map   the game map where the actor is located
     * @return a randomly selected appropriate monologue
     */
    public String getRandomMonologue(Actor actor, GameMap map) {
        List<String> availableMonologues = new ArrayList<>(baseMonologues);

        // Check the conditions and add corresponding monologue
        if (actor.getAttribute(BaseActorAttributes.HEALTH) < 50) {
            availableMonologues.addAll(conditionalMonologues.getOrDefault("LOW_HEALTH", new ArrayList<>()));
        }

        if (actor.getBalance() < 500) {
            availableMonologues.addAll(conditionalMonologues.getOrDefault("LOW_RUNES", new ArrayList<>()));
        }

        if (actor.getItemInventory().isEmpty()) {
            availableMonologues.addAll(conditionalMonologues.getOrDefault("EMPTY_INVENTORY", new ArrayList<>()));
        }

        // Check if surrounding is cursed entities
        Location location = map.locationOf(actor);
        for (Exit exit : location.getExits()) {
            Location surroundingLocation = exit.getDestination();
            Ground surroundingGround = surroundingLocation.getGround();
            if (surroundingGround.hasCapability(Status.CURSED_ENTITIES)) {
                availableMonologues.addAll(conditionalMonologues.getOrDefault("SURROUND_CURSE", new ArrayList<>()));
                break;
            }
        }

        return availableMonologues.get(new Random().nextInt(availableMonologues.size()));
    }
}
