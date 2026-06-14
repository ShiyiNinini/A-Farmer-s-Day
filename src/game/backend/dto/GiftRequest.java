package game.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record GiftRequest(@NotBlank String npc, @NotBlank String itemName) {
}
