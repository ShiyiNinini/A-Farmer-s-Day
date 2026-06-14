package game.backend.engine.dto;

import java.time.Instant;

public record ErrorResponseDto(String message, int status, Instant timestamp) {
}
