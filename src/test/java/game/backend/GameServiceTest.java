package game.backend;

import game.backend.domain.CropType;
import game.backend.domain.GameActionException;
import game.backend.dto.ActionResultDto;
import game.backend.dto.GameStateDto;
import game.backend.dto.GiftRequest;
import game.backend.dto.HarvestRequest;
import game.backend.dto.PlantRequest;
import game.backend.dto.PurchaseRequest;
import game.backend.dto.WaterRequest;
import game.backend.repository.GameSaveRepository;
import game.backend.service.GameService;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameServiceTest {
    private final GameSaveRepository repository = new InMemoryGameSaveRepository();
    private final GameService service = new GameService(repository);

    @Test
    void purchaseDeductsRunesAndAddsInventoryItem() {
        GameStateDto created = service.createGame();

        ActionResultDto result = service.purchase(created.gameId(), new PurchaseRequest("Kale", "Watering Can"));
        GameStateDto state = service.getGame(created.gameId());

        assertThat(result.message()).contains("purchased Watering Can");
        assertThat(state.runes()).isEqualTo(250);
        assertThat(state.inventory()).containsEntry("Watering Can", 1);
    }

    @Test
    void purchaseFailsWhenRunesAreInsufficient() {
        GameStateDto created = service.createGame();

        assertThatThrownBy(() -> service.purchase(created.gameId(), new PurchaseRequest("Kale", "Dragonslayer Greatsword")))
                .isInstanceOf(GameActionException.class)
                .hasMessageContaining("not enough runes");
    }

    @Test
    void plantingWateringAndHarvestingProducesFruitAndRestoresSoil() {
        GameStateDto created = service.createGame();
        String gameId = created.gameId();

        service.plant(gameId, new PlantRequest(CropType.APPLE, 2, 1));
        service.purchase(gameId, new PurchaseRequest("Kale", "Watering Can"));
        service.purchase(gameId, new PurchaseRequest("Sellen", "Axe"));
        service.water(gameId, new WaterRequest(2, 1));
        ActionResultDto watered = service.water(gameId, new WaterRequest(2, 1));
        ActionResultDto harvested = service.harvest(gameId, new HarvestRequest(2, 1));
        GameStateDto state = service.getGame(gameId);

        assertThat(watered.message()).contains("now bears fruit");
        assertThat(harvested.message()).contains("harvested Apple");
        assertThat(state.inventory()).containsEntry("Apple", 1);
        assertThat(state.farmPlots()).allMatch(plot -> plot.x() != 2 || plot.y() != 1 || plot.crop() == null);
    }

    @Test
    void giftingUpdatesFavorabilityWithinBounds() {
        GameStateDto created = service.createGame();
        String gameId = created.gameId();
        service.grantItemForTesting(gameId, "Omen Sheep Egg", 10);

        for (int i = 0; i < 10; i++) {
            service.gift(gameId, new GiftRequest("Kale", "Omen Sheep Egg"));
        }

        GameStateDto state = service.getGame(gameId);
        assertThat(state.npcFavorability()).containsEntry("Kale", 100);
    }
}
