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

    public BossComponent(String name, Status type) {
        this.name = name;
        this.componentType = type;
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

    /**
     * Grows this component - to be overridden by subclasses
     */
    public String grow(Actor actor, GameMap map) {
        return name + " grows";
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

                // Try to grow the branch (might not grow if already grown)
                String growthResult = component.grow(actor, map);

                // Only append result if it's not empty (branches that can't grow return empty string)
                if (!growthResult.isEmpty()) {
                    result.append(growthResult);
                }

                // Recursively process ONLY the sub-components that existed before this component grew
                String subGrowth = processExistingSubComponents(subComponentsBeforeGrowth, actor, map);
                if (!subGrowth.isEmpty()) {
                    result.append(subGrowth);
                }
            }
        }

        return result.toString();
    }
}
