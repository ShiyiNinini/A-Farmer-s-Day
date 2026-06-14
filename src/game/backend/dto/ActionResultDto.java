package game.backend.dto;

public record ActionResultDto(String gameId, String message, GameStateDto state) {
}
