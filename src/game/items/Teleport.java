package game.items;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

public class Teleport extends Item {
    private Action teleportAction;

    public Teleport(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    // Method to add a teleport action ( moving actor to a destination)
    public void addTeleportAction(Action newAction) {
        this.teleportAction = newAction;
    }

    @Override
    public ActionList allowableActions(Location location) {
        ActionList actions = super.allowableActions(location);
        actions.add(teleportAction);
        return actions;
    }
}

