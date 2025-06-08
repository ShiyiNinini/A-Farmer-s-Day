package game.items;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Base class for boss components that can be attached to boss creatures.
 * This abstract component system allows bosses to grow and develop additional parts
 * that contribute to their overall power and abilities.
 *
 * Components form a tree structure where each component can have sub-components.
 * The main types of components are:
 * - Branches: Can grow additional sub-components and contribute damage
 * - Leaves: Provide healing abilities and contribute damage
 *
 * This class provides the foundation for the component growth system, including
 * recursive processing of sub-components and growth coordination.
 *
 * @see Branch
 * @see Leaf
 * @see Status
 * @author Yang Derun
 */
public class BossComponent {

    /**
     * The name of this component
     */
    protected String name;

    /**
     * List of sub-components attached to this component
     */
    protected List<BossComponent> components = new ArrayList<>();

    /**
     * Shared random number generator for all components
     */
    protected static Random random = new Random();

    /**
     * The type of this component (BOSS_BRANCH or BOSS_LEAF)
     */
    protected Status componentType;

    /**
     * Constructor for creating a boss component.
     *
     * @param name the name of the component
     * @param type the type of the component (BOSS_BRANCH or BOSS_LEAF)
     */
    public BossComponent(String name, Status type) {
        this.name = name;
        this.componentType = type;
    }

    /**
     * Gets the name of this component.
     *
     * @return the component's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the list of sub-components attached to this component.
     *
     * @return a list of sub-components
     */
    public List<BossComponent> getComponents() {
        return components;
    }

    /**
     * Gets the type of this component.
     *
     * @return the component type (BOSS_BRANCH or BOSS_LEAF)
     */
    public Status getComponentType() {
        return componentType;
    }

    /**
     * Executes the growth behavior for this component.
     * This is the base implementation that should be overridden by subclasses
     * to provide specific growth behaviors.
     *
     * @param actor the actor that owns this component
     * @param map   the game map
     * @return a string describing the growth result
     */
    public String grow(Actor actor, GameMap map) {
        return name + " grows";
    }

    /**
     * Recursively processes growth for a specific list of existing sub-components.
     * This method ensures that only components that existed before the current growth
     * cycle are processed, preventing infinite growth loops.
     *
     * The method:
     * 1. Processes each existing branch component for growth
     * 2. Captures sub-components before growth to maintain proper ordering
     * 3. Recursively processes sub-components that existed before growth
     * 4. Only appends non-empty growth results
     *
     * @param existingSubComponents the list of sub-components that existed before current growth
     * @param actor                 the actor performing the growth
     * @param map                   the game map
     * @return a string describing all growth results from the sub-components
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
