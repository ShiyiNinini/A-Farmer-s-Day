package game.actions;

/**
 * Interface representing an actor's favorability system.
 * This interface provides methods to manage and check favorability levels.
 */
public interface Favorability {

    int getFavorability();

    void modifyFavorability(int amount);

    boolean isMaxFavorability();

    boolean isMinFavorability();
} 