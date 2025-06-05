package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BossComponent {

    protected String name;
    protected List<BossComponent> components = new ArrayList<>();
    protected static Random random = new Random();
    protected Status componentType;
    protected int componentId;

    // Separate counters for different component types
    private static int nextBranchId = 1;
    private static int nextLeafId = 1;

    public BossComponent(String name, Status type) {
        this.name = name;
        this.componentType = type;
        this.componentId = assignNextId(type);
    }

    /**
     * Assigns the next available ID for the given component type
     * @param type the component type
     * @return the assigned ID
     */
    private static int assignNextId(Status type) {
        if (type == Status.BOSS_BRANCK) {
            return nextBranchId++;
        } else if (type == Status.BOSS_LEAF) {
            return nextLeafId++;
        } else {
            // Fallback for other types (shouldn't happen in current design)
            return 1;
        }
    }

    public String getName() {
        return name;
    }

    public List<BossComponent> getComponents() {
        return components;
    }

    public Status getComponentType() {
        return componentType;
    }


    public String getNameWithId() {
        return name + " #" + componentId;
    }

    /**
     * Grows this component - to be overridden by subclasses
     */
    public String grow(Actor actor, GameMap map) {
        return getNameWithId() + " grows";
    }

    /**
     * Helper method to process a specific list of existing sub-components
     */
    public String processExistingSubComponents(List<BossComponent> existingSubComponents, Actor actor, GameMap map) {
        StringBuilder result = new StringBuilder();

        for (BossComponent component : existingSubComponents) {
            if (component.getComponentType() == Status.BOSS_BRANCK) {
                // Capture sub-components BEFORE this component grows
                List<BossComponent> subComponentsBeforeGrowth = new ArrayList<>(component.getComponents());

                // Each branch ALWAYS grows something
                String growthResult = component.grow(actor, map);
                result.append(growthResult).append(".\n");

                // Recursively process ONLY the sub-components that existed before this component grew
                String subGrowth = processExistingSubComponents(subComponentsBeforeGrowth, actor, map);
                if (!subGrowth.isEmpty()) {
                    result.append(subGrowth);
                }
            }
        }

        return result.toString();
    }

    /**
     * Resets the ID counters - mainly for testing purposes
     */
    public static void resetIdCounter() {
        nextBranchId = 1;
        nextLeafId = 1;
    }
}
