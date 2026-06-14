package game.backend.domain;

public enum CropType {
    APPLE("Apple", "Apple Seed", 15, 2, 30),
    BANANA("Banana", "Banana Seed", 30, 4, 75),
    PEAR("Pear", "Pear Seed", 35, 3, 50);

    private final String fruitName;
    private final String seedName;
    private final int plantingStaminaCost;
    private final int requiredWaterings;
    private final int harvestStaminaCost;

    CropType(String fruitName, String seedName, int plantingStaminaCost, int requiredWaterings, int harvestStaminaCost) {
        this.fruitName = fruitName;
        this.seedName = seedName;
        this.plantingStaminaCost = plantingStaminaCost;
        this.requiredWaterings = requiredWaterings;
        this.harvestStaminaCost = harvestStaminaCost;
    }

    public String fruitName() {
        return fruitName;
    }

    public String seedName() {
        return seedName;
    }

    public int plantingStaminaCost() {
        return plantingStaminaCost;
    }

    public int requiredWaterings() {
        return requiredWaterings;
    }

    public int harvestStaminaCost() {
        return harvestStaminaCost;
    }
}
