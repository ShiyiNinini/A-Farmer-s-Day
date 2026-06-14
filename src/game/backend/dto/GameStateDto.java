package game.backend.dto;

import java.util.List;
import java.util.Map;

public record GameStateDto(
        String gameId,
        int turn,
        int runes,
        int hitPoints,
        int maxHitPoints,
        int stamina,
        int maxStamina,
        Map<String, Integer> inventory,
        Map<String, Integer> npcFavorability,
        List<FarmPlotDto> farmPlots
) {
}
