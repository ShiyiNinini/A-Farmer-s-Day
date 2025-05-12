package game.actors;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.land.LandStatus;

import java.util.*;


public class Monologue {
    private List<String> baseMonologues;
    private Map<String, List<String>> conditionalMonologues;

    public Monologue() {
        this.baseMonologues = new ArrayList<>();
        this.conditionalMonologues = new HashMap<>();
    }

    public void addBaseMonologue(String monologue) {
        baseMonologues.add(monologue);
    }

    public void addConditionalMonologue(String condition, String monologue) {
        conditionalMonologues.computeIfAbsent(condition, k -> new ArrayList<>()).add(monologue);
    }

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
