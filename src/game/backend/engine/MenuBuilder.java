package game.backend.engine;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class MenuBuilder {
    public Map<String, Action> buildActions(Actor actor, GameMap map) {
        Location here = map.locationOf(actor);
        ActionList actions = collectActions(actor, map, here);
        return assignKeys(actor, actions);
    }

    private ActionList collectActions(Actor actor, GameMap map, Location here) {
        ActionList actions = new ActionList();
        for (Item item : actor.getItemInventory()) {
            actions.add(item.allowableActions(actor, map));
            actions.add(item.getDropAction(actor));
        }

        actions.add(here.getGround().allowableActions(actor, here, ""));

        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();
            if (map.isAnActorAt(destination)) {
                Actor otherActor = map.getActorAt(destination);
                actions.add(otherActor.allowableActions(actor, exit.getName(), map));
                for (Item item : actor.getItemInventory()) {
                    actions.add(item.allowableActions(otherActor, destination));
                }
            } else {
                actions.add(destination.getGround().allowableActions(actor, destination, exit.getName()));
            }
            actions.add(destination.getMoveAction(actor, exit.getName(), exit.getHotKey()));
        }

        for (Item item : here.getItems()) {
            actions.add(item.allowableActions(here));
            actions.add(item.getPickUpAction(actor));
        }
        actions.add(new DoNothingAction());
        return actions;
    }

    private Map<String, Action> assignKeys(Actor actor, ActionList actions) {
        List<Character> freeChars = new ArrayList<>();
        for (char c = 'a'; c <= 'z'; c++) {
            freeChars.add(c);
        }
        Map<String, Action> keyed = new LinkedHashMap<>();
        for (Action action : actions.asList()) {
            String key = action.hotkey();
            if (key == null || key.isBlank()) {
                if (freeChars.isEmpty()) {
                    continue;
                }
                key = String.valueOf(freeChars.remove(0));
            } else {
                freeChars.remove(Character.valueOf(key.charAt(0)));
            }
            keyed.putIfAbsent(key, action);
        }
        return keyed;
    }
}
