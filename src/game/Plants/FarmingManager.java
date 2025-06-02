package game.Plants;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.WaterAction;
import game.actions.HarvestAction;
import game.actors.Status;
import game.lands.Soil;
import java.util.HashMap;
import java.util.Map;

/**
 * FarmingManager manages all fruit trees in the farm.
 * This high-level class depends on the FruitTree abstraction, not concrete implementations.
 * Follows the Dependency Inversion Principle.
 *
 * @author Assistant
 */
public class FarmingManager {
    // Core attribute: depends on FruitTree abstraction, not concrete classes
    private static Map<FruitTree, TreeData> managedTrees = new HashMap<>();

    public FarmingManager() {}

    public static void registerTree(FruitTree tree) {
        managedTrees.putIfAbsent(tree, new TreeData());
    }

    /**
     * Water a tree using FruitTree abstraction.
     */
    public static String waterTree(Actor actor, FruitTree tree, GameMap map) {
        registerTree(tree);
        TreeData data = managedTrees.get(tree);

        if (data.hasFruit) {
            return "The " + tree + " already has fruit!";
        }

        data.waterCount++;
        if (data.waterCount >= tree.getRequiredWaterCount()) {
            data.hasFruit = true;
            return actor + " waters the " + tree + ". The tree now bears fruit!";
        } else {
            int remaining = tree.getRequiredWaterCount() - data.waterCount;
            return actor + " waters the " + tree + ". (" + data.waterCount + "/" +
                    tree.getRequiredWaterCount() + " waterings) [" + remaining + " more needed]";
        }
    }

    /**
     * Harvest a tree using FruitTree abstraction.
     */
    public static String harvestTree(Actor actor, FruitTree tree, GameMap map) {
        registerTree(tree);
        TreeData data = managedTrees.get(tree);

        int staminaCost = tree.getHarvestStaminaCost();

        if (actor.getAttribute(BaseActorAttributes.STAMINA) < staminaCost) {
            return actor + " doesn't have enough stamina to harvest from " + tree + "!";
        }

        if (data.hasFruit) {
            Item fruit = tree.createFruit();
            actor.addItemToInventory(fruit);
        }

        actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.DECREASE, staminaCost);

        // Convert back to soil and remove from management
        Location treeLocation = findTreeLocation(actor, tree, map);
        if (treeLocation != null) {
            treeLocation.setGround(new Soil());
            managedTrees.remove(tree);
        }

        return actor + " harvests the " + tree + ".";
    }

    /**
     * Get available actions for a tree using FruitTree abstraction.
     */
    public static ActionList getTreeActions(FruitTree tree, Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();

        if (direction.isEmpty()) {
            return actions;
        }

        registerTree(tree);
        TreeData data = managedTrees.get(tree);

        // Check if actor has watering can and tree can be watered
        boolean hasWateringCan = actor.hasCapability(Status.CAN);
        if (hasWateringCan && !data.hasFruit) {
            actions.add(new WaterAction(tree, location));
        }

        // Check if actor has axe
        boolean hasAxe = actor.hasCapability(Status.AXE);
        if (hasAxe && !data.hasFruit) {
            actions.add(new HarvestAction(tree, true)); // chopping
        }

        if (hasAxe && data.hasFruit) {
            actions.add(new HarvestAction(tree, false)); // harvesting
        }

        return actions;
    }

    /**
     * Get water count for a FruitTree.
     */
    public static int getTreeWaterCount(FruitTree tree) {
        return managedTrees.get(tree).waterCount;
    }

    /**
     * Get farming tip for a FruitTree.
     */
    public String getFarmingTip(FruitTree tree) {
        TreeData data = managedTrees.get(tree);

        if (data.waterCount == 0) {
            return "Tip: Start watering this tree to help it grow!";
        } else if (data.waterCount < tree.getRequiredWaterCount()) {
            int needed = tree.getRequiredWaterCount() - data.waterCount;
            return "Tip: " + needed + " more waterings needed for fruit!";
        } else {
            return "Tip: This tree is ready to harvest!";
        }
    }

    private static Location findTreeLocation(Actor actor, FruitTree tree, GameMap map) {
        Location actorLocation = map.locationOf(actor);
        for (Exit exit : actorLocation.getExits()) {
            if (exit.getDestination().getGround() == tree) {
                return exit.getDestination();
            }
        }
        return null;
    }

    /**
     * Simple data storage for tree state.
     */
    private static class TreeData {
        int waterCount = 0;
        boolean hasFruit = false;
    }
}