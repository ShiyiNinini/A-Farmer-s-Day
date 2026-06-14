package game.backend.dto;

import game.backend.domain.CropType;
import jakarta.validation.constraints.NotNull;

public record PlantRequest(@NotNull CropType cropType, int x, int y) {
}
