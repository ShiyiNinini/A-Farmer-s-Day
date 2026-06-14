package game.backend.engine;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.World;
import game.backend.engine.dto.EngineActionDto;
import game.backend.engine.dto.EngineActorDto;
import game.backend.engine.dto.EngineCellDto;
import game.backend.engine.dto.EngineGameStateDto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class EngineGameSession {
    private final String sessionId = UUID.randomUUID().toString();
    private final World world;
    private final WebDisplay display = new WebDisplay();
    private final MenuBuilder menuBuilder = new MenuBuilder();
    private final List<String> log = new ArrayList<>();
    private final List<String> commandHistory = new ArrayList<>();
    private int turn = 1;
    private Map<String, Action> currentActions = new LinkedHashMap<>();

    public EngineGameSession(World world) {
        this.world = world;
        rebuildActions();
        log.add("A Farmer's Day begins.");
    }

    public synchronized EngineGameStateDto execute(String key) {
        if (!currentActions.containsKey(key)) {
            log.add("Invalid action: " + key);
            return snapshot();
        }
        Actor player = world.getPlayer();
        GameMap playerMap = playerMap();
        Action action = currentActions.get(key);
        commandHistory.add(key);
        log.add(action.execute(player, playerMap));
        world.setLastAction(player, action);
        runNpcTurns();
        tickMaps();
        turn++;
        rebuildActions();
        log.addAll(display.drainLines());
        trimLog();
        return snapshot();
    }

    public synchronized EngineGameStateDto snapshot() {
        GameMap map = playerMap();
        Actor player = world.getPlayer();
        Location playerLocation = map.locationOf(player);
        List<EngineCellDto> cells = new ArrayList<>();
        for (int y : map.getYRange()) {
            for (int x : map.getXRange()) {
                Location location = map.at(x, y);
                Actor actor = location.containsAnActor() ? location.getActor() : null;
                List<String> items = location.getItems().stream().map(Object::toString).toList();
                cells.add(new EngineCellDto(
                        x,
                        y,
                        location.getDisplayChar(),
                        location.getGround().toString(),
                        actor == null ? null : actor.toString(),
                        items,
                        actor == player
                ));
            }
        }

        List<EngineActionDto> actions = currentActions.entrySet().stream()
                .map(entry -> new EngineActionDto(entry.getKey(), entry.getValue().menuDescription(player), entry.getValue().getClass().getSimpleName()))
                .toList();

        return new EngineGameStateDto(
                sessionId,
                map.toString(),
                map.getXRange().max() + 1,
                map.getYRange().max() + 1,
                turn,
                new EngineActorDto(player.toString(), player.getDisplayChar(), playerLocation.x(), playerLocation.y(), player.toString()),
                player.getItemInventory().stream().map(Object::toString).toList(),
                cells,
                actions,
                List.copyOf(log),
                !world.getActorLocations().contains(player)
        );
    }

    public String sessionId() {
        return sessionId;
    }

    public synchronized List<String> commandHistory() {
        return List.copyOf(commandHistory);
    }

    private void runNpcTurns() {
        Actor player = world.getPlayer();
        for (Actor actor : world.getActorLocations()) {
            if (actor == player || !world.getActorLocations().contains(actor)) {
                continue;
            }
            GameMap map = world.getActorLocations().locationOf(actor).map();
            Action action = actor.playTurn(new edu.monash.fit2099.engine.actions.ActionList(), world.getLastAction(actor), map, display);
            world.setLastAction(actor, action);
            String result = action.execute(actor, map);
            if (result != null && !result.isBlank()) {
                log.add(result);
            }
        }
    }

    private void tickMaps() {
        for (GameMap gameMap : world.getGameMaps()) {
            gameMap.tick();
        }
    }

    private void rebuildActions() {
        currentActions = menuBuilder.buildActions(world.getPlayer(), playerMap());
    }

    private GameMap playerMap() {
        return world.getActorLocations().locationOf(world.getPlayer()).map();
    }

    private void trimLog() {
        while (log.size() > 40) {
            log.remove(0);
        }
    }
}
