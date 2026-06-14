package game.backend.api;

import game.backend.engine.EngineGameSession;
import game.backend.engine.EngineGameSessionRegistry;
import game.backend.engine.dto.EngineCommandRequest;
import game.backend.engine.dto.EngineGameStateDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/engine-game")
public class EngineGameController {
    private final EngineGameSessionRegistry registry;

    public EngineGameController(EngineGameSessionRegistry registry) {
        this.registry = registry;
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
}
