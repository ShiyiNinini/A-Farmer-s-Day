package game.creature;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.Egg;
import game.GoldenEgg;
import game.action.GameTime;
import game.action.WanderBehaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;


/**
 * The GoldenBeetle class represents a Golden Beetle NPC in the game.
 * It extends the NPC class and implements the Reproducible interface to allow reproduction.
 */
public class GoldenBeetle extends NPC implements Reproducible {
    private GameTime gameTime;  // Use GameTime instance to track time
    private int maxTime;

    /**
     * Constructor for the GoldenBeetle class.
     * Initializes the GoldenBeetle with its name, display character, and hit points.
     *
     * @param name        the name of the GoldenBeetle
     * @param displayChar the character that will represent the GoldenBeetle in the display
     * @param hitPoints   the GoldenBeetle's starting hit points
     */
    public GoldenBeetle(String name, char displayChar, int hitPoints,int maxTime) {
        super(name, displayChar, hitPoints);
        this.gameTime = new GameTime(maxTime);  // Initialize GameTime with maxTime
        this.maxTime = maxTime;

    }

    /**
     * Override the playTurn method to add behavior specific to the GoldenBeetle.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        System.out.println("GoldenBeetle location: " + map.locationOf(this).toString());
        Location currentLocation = map.locationOf(this);

        if (currentLocation != null) {
            if (gameTime.turnTimer(this, map)) {
                Egg goldenEgg = produceEgg();
                if (goldenEgg != null) {
                    currentLocation.addItem(goldenEgg);
                    System.out.println("A Golden Egg has been produced at: " + currentLocation.toString());
                } else {
                    System.out.println("Error: GoldenEgg is null.");
                }
            }
        } else {
            System.out.println("Error: GoldenBeetle's location is null.");
        }

        // Wandering behavior
        WanderBehaviour wanderBehaviour = new WanderBehaviour();
        return wanderBehaviour.getAction(this, map);
    }



    /**
     * Implement the produceEgg method from the Reproducible interface.
     * This method returns an Egg that represents the GoldenBeetle's offspring.
     *
     * @return a new Egg object representing the GoldenBeetle's egg
     */
    @Override
    public Egg produceEgg() {
        // Here, you could customize the Egg type or behavior as needed.
        return new GoldenEgg("GoldenEgg",'0',true);
    }
}

