package game.backend.engine.dto;

import java.util.List;

public record EngineGameStateDto(
        String sessionId,
        String mapName,
        int width,
        int height,
        int turn,
        EngineActorDto player,
        List<String> inventory,
        List<EngineCellDto> cells,
        List<EngineActionDto> actions,
        List<String> log,
        boolean gameOver
) {
}
