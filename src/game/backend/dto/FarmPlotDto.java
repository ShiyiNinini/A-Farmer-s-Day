package game.backend.dto;

import game.backend.domain.CropType;

public record FarmPlotDto(int x, int y, CropType crop, int waterCount, boolean fruitReady) {
}
