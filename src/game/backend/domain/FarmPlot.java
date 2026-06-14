package game.backend.domain;

import com.fasterxml.jackson.annotation.JsonAutoDetect;

@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public class FarmPlot {
    private int x;
    private int y;
    private CropType crop;
    private int waterCount;
    private boolean fruitReady;

    public FarmPlot() {
    }

    public FarmPlot(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public CropType getCrop() {
        return crop;
    }

    public void setCrop(CropType crop) {
        this.crop = crop;
    }

    public int getWaterCount() {
        return waterCount;
    }

    public void setWaterCount(int waterCount) {
        this.waterCount = waterCount;
    }

    public boolean isFruitReady() {
        return fruitReady;
    }

    public void setFruitReady(boolean fruitReady) {
        this.fruitReady = fruitReady;
    }

    public boolean isEmpty() {
        return crop == null;
    }

    public void plant(CropType crop) {
        this.crop = crop;
        this.waterCount = 0;
        this.fruitReady = false;
    }

    public boolean water() {
        if (crop == null || fruitReady) {
            return fruitReady;
        }
        waterCount++;
        fruitReady = waterCount >= crop.requiredWaterings();
        return fruitReady;
    }

    public CropType harvest() {
        CropType harvested = crop;
        crop = null;
        waterCount = 0;
        fruitReady = false;
        return harvested;
    }
}
