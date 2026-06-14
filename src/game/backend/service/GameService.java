package game.backend.service;

import game.backend.domain.CropType;
import game.backend.domain.FarmPlot;
import game.backend.domain.FavorabilityRules;
import game.backend.domain.GameActionException;
import game.backend.domain.GameSave;
import game.backend.domain.MerchantCatalog;
import game.backend.domain.ShopItem;
import game.backend.dto.ActionResultDto;
import game.backend.dto.FarmPlotDto;
import game.backend.dto.GameStateDto;
import game.backend.dto.GiftRequest;
import game.backend.dto.HarvestRequest;
import game.backend.dto.PlantRequest;
import game.backend.dto.PurchaseRequest;
import game.backend.dto.WaterRequest;
import game.backend.repository.GameSaveRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;

@Service
public class GameService {
    private final GameSaveRepository repository;
    private final MerchantCatalog merchantCatalog = new MerchantCatalog();
    private final FavorabilityRules favorabilityRules = new FavorabilityRules();

    public GameService(GameSaveRepository repository) {
        this.repository = repository;
    }

    public GameStateDto createGame() {
        return toDto(repository.save(GameSave.newGame()));
    }

    public GameStateDto getGame(String gameId) {
        return toDto(load(gameId));
    }

    public ActionResultDto purchase(String gameId, PurchaseRequest request) {
        GameSave save = load(gameId);
        ShopItem item = merchantCatalog.getItem(request.merchant(), request.itemName());
        save.deductRunes(item.price());
        save.addItem(item.name(), 1);
        repository.save(save);
        return result(save, "Farmer purchased " + item.name() + " from " + request.merchant() + ".");
    }

    public ActionResultDto plant(String gameId, PlantRequest request) {
        GameSave save = load(gameId);
        CropType cropType = request.cropType();
        FarmPlot plot = save.plotAt(request.x(), request.y());
        if (!plot.isEmpty()) {
            throw GameActionException.badRequest("Farm plot already contains a crop.");
        }
        save.removeItem(cropType.seedName(), 1);
        save.spendStamina(cropType.plantingStaminaCost());
        plot.plant(cropType);
        repository.save(save);
        return result(save, "Farmer planted " + cropType.seedName() + " at (" + request.x() + ", " + request.y() + ").");
    }

    public ActionResultDto water(String gameId, WaterRequest request) {
        GameSave save = load(gameId);
        if (!save.getInventory().containsKey("Watering Can")) {
            throw GameActionException.badRequest("Farmer needs a Watering Can.");
        }
        FarmPlot plot = save.plotAt(request.x(), request.y());
        if (plot.isEmpty()) {
            throw GameActionException.badRequest("There is no crop to water at this plot.");
        }
        boolean ready = plot.water();
        repository.save(save);
        String message = ready
                ? "Farmer watered the " + plot.getCrop().fruitName() + " tree. It now bears fruit."
                : "Farmer watered the " + plot.getCrop().fruitName() + " tree.";
        return result(save, message);
    }

    public ActionResultDto harvest(String gameId, HarvestRequest request) {
        GameSave save = load(gameId);
        if (!save.getInventory().containsKey("Axe")) {
            throw GameActionException.badRequest("Farmer needs an Axe.");
        }
        FarmPlot plot = save.plotAt(request.x(), request.y());
        if (plot.isEmpty()) {
            throw GameActionException.badRequest("There is no tree to harvest at this plot.");
        }
        CropType cropType = plot.getCrop();
        save.spendStamina(cropType.harvestStaminaCost());
        boolean fruitReady = plot.isFruitReady();
        plot.harvest();
        String message;
        if (fruitReady) {
            save.addItem(cropType.fruitName(), 1);
            message = "Farmer harvested " + cropType.fruitName() + " and chopped down the tree.";
        } else {
            message = "Farmer chopped down the " + cropType.fruitName() + " tree before it bore fruit.";
        }
        repository.save(save);
        return result(save, message);
    }

    public ActionResultDto gift(String gameId, GiftRequest request) {
        GameSave save = load(gameId);
        save.removeItem(request.itemName(), 1);
        int change = favorabilityRules.changeFor(request.itemName());
        save.adjustFavorability(request.npc(), change);
        repository.save(save);
        return result(save, "Farmer gifted " + request.itemName() + " to " + request.npc() + " (" + signed(change) + " favorability).");
    }

    public ActionResultDto nextTurn(String gameId) {
        GameSave save = load(gameId);
        save.nextTurn();
        repository.save(save);
        return result(save, "Turn advanced to " + save.getTurn() + ".");
    }

    public void grantItemForTesting(String gameId, String itemName, int quantity) {
        GameSave save = load(gameId);
        save.addItem(itemName, quantity);
        repository.save(save);
    }

    private GameSave load(String gameId) {
        return repository.findByGameId(gameId)
                .orElseThrow(() -> GameActionException.notFound("Game save not found: " + gameId));
    }

    private ActionResultDto result(GameSave save, String message) {
        return new ActionResultDto(save.getGameId(), message, toDto(save));
    }

    private GameStateDto toDto(GameSave save) {
        return new GameStateDto(
                save.getGameId(),
                save.getTurn(),
                save.getRunes(),
                save.getHitPoints(),
                save.getMaxHitPoints(),
                save.getStamina(),
                save.getMaxStamina(),
                new LinkedHashMap<>(save.getInventory()),
                new LinkedHashMap<>(save.getNpcFavorability()),
                save.getFarmPlots().stream()
                        .map(plot -> new FarmPlotDto(plot.getX(), plot.getY(), plot.getCrop(), plot.getWaterCount(), plot.isFruitReady()))
                        .toList()
        );
    }

    private String signed(int value) {
        return value > 0 ? "+" + value : String.valueOf(value);
    }
}
