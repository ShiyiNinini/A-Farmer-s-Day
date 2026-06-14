package game.backend.api;

import game.backend.engine.EngineGameSession;
import game.backend.engine.EngineGameSessionRegistry;
import game.backend.engine.dto.EngineCommandRequest;
import game.backend.engine.dto.EngineGameStateDto;
import game.backend.save.GameSaveService;
import game.backend.save.dto.CreateSaveRequest;
import game.backend.save.dto.GameSaveDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/engine-game")
public class EngineGameController {
    private final EngineGameSessionRegistry registry;
    private final GameSaveService saveService;

    public EngineGameController(EngineGameSessionRegistry registry, GameSaveService saveService) {
        this.registry = registry;
        this.saveService = saveService;
    }

    @PostMapping
    public EngineGameStateDto create() {
        return registry.create().snapshot();
    }

    @GetMapping("/{sessionId}")
    public EngineGameStateDto get(@PathVariable String sessionId) {
        return registry.get(sessionId).snapshot();
    }

    @PostMapping("/{sessionId}/commands")
    public EngineGameStateDto command(@PathVariable String sessionId, @RequestBody EngineCommandRequest request) {
        EngineGameSession session = registry.get(sessionId);
        return session.execute(request.key());
    }

    @PostMapping("/{sessionId}/saves")
    public GameSaveDto save(@PathVariable String sessionId, @RequestBody(required = false) CreateSaveRequest request) {
        String name = request == null ? null : request.name();
        return saveService.save(sessionId, name);
    }

    @GetMapping("/saves")
    public List<GameSaveDto> saves() {
        return saveService.list();
    }

    @PostMapping("/saves/{saveId}/load")
    public EngineGameStateDto load(@PathVariable long saveId) {
        return saveService.load(saveId);
    }
}
