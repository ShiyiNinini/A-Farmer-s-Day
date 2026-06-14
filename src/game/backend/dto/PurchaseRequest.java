package game.backend.dto;

import jakarta.validation.constraints.NotBlank;

public record PurchaseRequest(@NotBlank String merchant, @NotBlank String itemName) {
}
