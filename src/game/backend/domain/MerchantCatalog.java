package game.backend.domain;

import java.util.Map;
import java.util.Optional;

public class MerchantCatalog {
    private final Map<String, Map<String, ShopItem>> stock = Map.of(
            "Kale", Map.of(
                    "Broadsword", new ShopItem("Broadsword", 100),
                    "Dragonslayer Greatsword", new ShopItem("Dragonslayer Greatsword", 1500),
                    "Watering Can", new ShopItem("Watering Can", 250)
            ),
            "Sellen", Map.of(
                    "Broadsword", new ShopItem("Broadsword", 100),
                    "Dragonslayer Greatsword", new ShopItem("Dragonslayer Greatsword", 1500),
                    "Katana", new ShopItem("Katana", 500),
                    "Axe", new ShopItem("Axe", 200)
            )
    );

    public ShopItem getItem(String merchant, String itemName) {
        return Optional.ofNullable(stock.get(merchant))
                .map(items -> items.get(itemName))
                .orElseThrow(() -> GameActionException.badRequest(merchant + " does not sell " + itemName + "."));
    }

    public Map<String, Map<String, ShopItem>> stock() {
        return stock;
    }
}
