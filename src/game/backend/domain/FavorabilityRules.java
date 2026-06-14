package game.backend.domain;

import java.util.Map;

public class FavorabilityRules {
    private final Map<String, Integer> changes = Map.of(
            "Omen Sheep Egg", 20,
            "Broadsword", 50,
            "Dragonslayer Greatsword", 50,
            "Golden Egg", -30,
            "Katana", -10
    );

    public int changeFor(String itemName) {
        Integer change = changes.get(itemName);
        if (change == null) {
            throw GameActionException.badRequest(itemName + " cannot be gifted.");
        }
        return change;
    }
}
