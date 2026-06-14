package game.backend.domain;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class GameSave {
    private String gameId;
    private int runes;
    private int hitPoints;
    private int maxHitPoints;
    private int stamina;
    private int maxStamina;
    private int turn;
    private Map<String, Integer> inventory = new LinkedHashMap<>();
    private Map<String, Integer> npcFavorability = new LinkedHashMap<>();
    private List<FarmPlot> farmPlots = new ArrayList<>();

    public static GameSave newGame() {
        GameSave save = new GameSave();
        save.gameId = UUID.randomUUID().toString();
        save.runes = 500;
        save.hitPoints = 100;
        save.maxHitPoints = 100;
        save.stamina = 200;
        save.maxStamina = 200;
        save.turn = 1;
        save.addItem(CropType.APPLE.seedName(), 1);
        save.addItem(CropType.BANANA.seedName(), 1);
        save.addItem(CropType.PEAR.seedName(), 1);
        save.npcFavorability.put("Kale", 0);
        save.npcFavorability.put("Sellen", 0);
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 3; x++) {
                save.farmPlots.add(new FarmPlot(x, y));
            }
        }
        return save;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public int getRunes() {
        return runes;
    }

    public void setRunes(int runes) {
        this.runes = runes;
    }

    public void deductRunes(int amount) {
        if (runes < amount) {
            throw GameActionException.badRequest("Farmer does not have enough runes.");
        }
        runes -= amount;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public void setHitPoints(int hitPoints) {
        this.hitPoints = hitPoints;
    }

    public int getMaxHitPoints() {
        return maxHitPoints;
    }

    public void setMaxHitPoints(int maxHitPoints) {
        this.maxHitPoints = maxHitPoints;
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = stamina;
    }

    public int getMaxStamina() {
        return maxStamina;
    }

    public void setMaxStamina(int maxStamina) {
        this.maxStamina = maxStamina;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public void nextTurn() {
        turn++;
        stamina = Math.min(maxStamina, stamina + 5);
    }

    public Map<String, Integer> getInventory() {
        return inventory;
    }

    public void setInventory(Map<String, Integer> inventory) {
        this.inventory = inventory;
    }

    public Map<String, Integer> getNpcFavorability() {
        return npcFavorability;
    }

    public void setNpcFavorability(Map<String, Integer> npcFavorability) {
        this.npcFavorability = npcFavorability;
    }

    public List<FarmPlot> getFarmPlots() {
        return farmPlots;
    }

    public void setFarmPlots(List<FarmPlot> farmPlots) {
        this.farmPlots = farmPlots;
    }

    public void addItem(String itemName, int quantity) {
        inventory.merge(itemName, quantity, Integer::sum);
    }

    public void removeItem(String itemName, int quantity) {
        int current = inventory.getOrDefault(itemName, 0);
        if (current < quantity) {
            throw GameActionException.badRequest("Farmer does not have " + itemName + ".");
        }
        if (current == quantity) {
            inventory.remove(itemName);
        } else {
            inventory.put(itemName, current - quantity);
        }
    }

    public void spendStamina(int amount) {
        if (stamina < amount) {
            throw GameActionException.badRequest("Farmer does not have enough stamina.");
        }
        stamina -= amount;
    }

    public FarmPlot plotAt(int x, int y) {
        return farmPlots.stream()
                .filter(plot -> plot.getX() == x && plot.getY() == y)
                .findFirst()
                .orElseThrow(() -> GameActionException.badRequest("Farm plot does not exist at (" + x + ", " + y + ")."));
    }

    public void adjustFavorability(String npc, int amount) {
        if (!npcFavorability.containsKey(npc)) {
            throw GameActionException.badRequest("Unknown NPC: " + npc + ".");
        }
        int next = Math.max(-100, Math.min(100, npcFavorability.get(npc) + amount));
        npcFavorability.put(npc, next);
    }
}
