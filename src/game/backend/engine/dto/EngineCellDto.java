package game.backend.engine.dto;

import java.util.List;

public record EngineCellDto(
        int x,
        int y,
        char displayChar,
        String ground,
        String actor,
        List<String> items,
        boolean player
) {
}
