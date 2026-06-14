package game.backend.api;

import game.backend.dto.ActionResultDto;
import game.backend.dto.GameStateDto;
import game.backend.dto.GiftRequest;
import game.backend.dto.HarvestRequest;
import game.backend.dto.PlantRequest;
import game.backend.dto.PurchaseRequest;
import game.backend.dto.WaterRequest;
import game.backend.service.GameService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/games")
public class GameController {
    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    @PostMapping
    public GameStateDto createGame() {
        return service.createGame();
    }

    @GetMapping("/{gameId}")
    public GameStateDto getGame(@PathVariable String gameId) {
        return service.getGame(gameId);
    }

    @PostMapping("/{gameId}/actions/purchase")
    public ActionResultDto purchase(@PathVariable String gameId, @Valid @RequestBody PurchaseRequest request) {
        return service.purchase(gameId, request);
    }

    @PostMapping("/{gameId}/actions/plant")
    public ActionResultDto plant(@PathVariable String gameId, @Valid @RequestBody PlantRequest request) {
        return service.plant(gameId, request);
    }

    @PostMapping("/{gameId}/actions/water")
    public ActionResultDto water(@PathVariable String gameId, @RequestBody WaterRequest request) {
        return service.water(gameId, request);
    }

    @PostMapping("/{gameId}/actions/harvest")
    public ActionResultDto harvest(@PathVariable String gameId, @RequestBody HarvestRequest request) {
        return service.harvest(gameId, request);
    }

    @PostMapping("/{gameId}/actions/gift")
    public ActionResultDto gift(@PathVariable String gameId, @Valid @RequestBody GiftRequest request) {
        return service.gift(gameId, request);
    }

    @PostMapping("/{gameId}/turns")
    public ActionResultDto nextTurn(@PathVariable String gameId) {
        return service.nextTurn(gameId);
    }
}
