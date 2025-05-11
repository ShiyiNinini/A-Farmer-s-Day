package game.creature;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Location;
import game.ConsumeAction;
import game.Egg;
import game.FollowBehaviour;
import game.GoldenEgg;
import game.action.AttackAction;
import game.action.GameTime;
import game.action.WanderBehaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;

import game.actors.Status;


public class GoldenBeetle extends NPC implements Reproducible {
    private GameTime gameTime;  // Use GameTime instance to track time
    private int maxTime;
    private int followTurns;  // Counter to track the number of turns spent following

    // Constructor
    public GoldenBeetle(String name, char displayChar, int hitPoints, int maxTime) {
        super(name, displayChar, hitPoints);
        this.gameTime = new GameTime(maxTime);  // Initialize GameTime with maxTime
        this.maxTime = maxTime;
        this.followTurns = 0;  // Initialize followTurns to 0
        this.addCapability(Status.HOSTILE_TO_ENEMY);
    }

    // Override playTurn method
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        //System.out.println("GoldenBeetle location: " + map.locationOf(this).toString());
        Location currentLocation = map.locationOf(this);

        if (currentLocation != null) {

            // Egg production logic
            if (gameTime.turnTimer(this, map)) {
                Egg goldenEgg = produceEgg();
                if (goldenEgg != null) {
                    currentLocation.addItem(goldenEgg);
                    //System.out.println("A Golden Egg has been produced at: " + currentLocation);
                } else {
                    System.out.println("Error: GoldenEgg is null.");
                }
            }

            // Search for an actor with Status.FOLLOWABLE in the surrounding 8 tiles
            int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
            int[] dy = {0, 1, 1, 1, 0, -1, -1, -1};

            for (int i = 0; i < 8; i++) {
                int newX = currentLocation.x() + dx[i];
                int newY = currentLocation.y() + dy[i];

                // Ensure the coordinates are within bounds
                if (map.getXRange().contains(newX) && map.getYRange().contains(newY)) {
                    Location surroundingLocation = map.at(newX, newY);
                    Actor actorAtLocation = surroundingLocation.getActor();


                    if (actorAtLocation != null && actorAtLocation.hasCapability(Status.FOLLOWABLE)) {
                        String targetActorName= actorAtLocation.getClass().getSimpleName();
                        System.out.println(" Found Target actor: " + targetActorName);

                        // If beetle has been following for 5 turns, stop and produce an egg
                        if (followTurns >= 5) {
                            followTurns = 0;  // Reset counter after producing an egg
                            Egg goldenEgg = produceEgg();
                            if (goldenEgg != null) {
                                currentLocation.addItem(goldenEgg);
                                //System.out.println("A Golden Egg has been produced at: " + currentLocation);
                            } else {
                                System.out.println("Error: GoldenEgg is null.");
                            }
                        }

                        FollowBehaviour followBehaviour = new FollowBehaviour(actorAtLocation);
                        Action followAction = followBehaviour.getAction(this, map);
                        if (followAction != null) {
                            followTurns++;  // Increment counter if following
                            System.out.println("Following actor: " + actorAtLocation + "follow turn" + followTurns);
                            return followAction;
                        }
                    }
                }
            }
        } else {
            System.out.println("Error: GoldenBeetle's location is null.");
        }

        // If no actor is found to follow, wander
        WanderBehaviour wanderBehaviour = new WanderBehaviour();
        return wanderBehaviour.getAction(this, map);
    }

    // Method to produce egg
    @Override
    public Egg produceEgg() {
        return new GoldenEgg("GoldenEgg", '0', true);
    }


    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        Location currentLocation = map.locationOf(this);
        // Define directions (surrounding locations)
        int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
        int[] dy = {0, 1, 1, 1, 0, -1, -1, -1};

        for (int i = 0; i < 8; i++) {
            int newX = currentLocation.x() + dx[i];
            int newY = currentLocation.y() + dy[i];
            // Ensure the coordinates are within bounds
            if (map.getXRange().contains(newX) && map.getYRange().contains(newY)) {
                Location surroundingLocation = map.at(newX, newY);
                Actor actorAtLocation = surroundingLocation.getActor();

                if (actorAtLocation != null) {
                    if (actorAtLocation.hasCapability(Status.FARMER)) {
                        actions.add(new ConsumeAction(this, direction, map));
                    }
                }

            }
        }
        if (otherActor.hasCapability(Status.HOSTILE_TO_ENEMY)) {
            actions.add(new AttackAction(otherActor, direction));
        }


        return actions;

    }
}


