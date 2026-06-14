package game.backend.save.dto;

import java.time.Instant;

public record GameSaveDto(
        long id,
        String name,
        int turn,
        int commandCount,
        Instant createdAt,
        Instant updatedAt
) {
}
