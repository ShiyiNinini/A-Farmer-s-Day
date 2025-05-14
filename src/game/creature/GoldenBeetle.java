package game.creature;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.GoldenEgg;
import game.action.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;

import game.actors.NPC;
import game.actors.Status;


public class GoldenBeetle extends NPC implements ProduceAbility, ConsumeAbility {
    private int turnCount= 0;
    private static final int MAX_TURN_COUNT = 5;

    // Constructor
    public GoldenBeetle(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
    }

    @Override
    public boolean offSpring(Actor actor, Location location) {
        turnCount++;
        if(turnCount >= MAX_TURN_COUNT){
            turnCount = 0;
            return true;
        }
        return false;
    }

    @Override
    public String canProduction(Actor actor, Location location) {
        if(this.offSpring(actor, location)){
            GoldenEgg goldenEgg = new GoldenEgg();
            location.addItem(goldenEgg);
            return actor + " laid an golden beetle egg.";
        }
        return actor + " is not ready to lay an egg yet.";
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        return super.playTurn(actions, lastAction, map, display);
    }

    @Override
    public boolean ifConsume(Actor actor, Location location) {
        for(Exit exit: location.getExits()){
            if(exit.getDestination().canActorEnter(this) && actor.hasCapability(Status.FARMER)){
                return true;
            }
        }
        return false;
    }

    @Override
    public String canConsume(Actor actor, Location location) {
        if(this.ifConsume(actor, location)){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE, 20);
            return actor + " consume golden beetle, so stamina increase 20";
        }
        return actor + "don't consumes omen golden beetle";
    }

    //    // Override playTurn method
//    @Override
//    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

//        //System.out.println("GoldenBeetle location: " + map.locationOf(this).toString());
//        Location currentLocation = map.locationOf(this);
//
//        if (currentLocation != null) {
//
//            // Egg production logic
//            if (gameTime.turnTimer(this, map)) {
//                Egg goldenEgg = produceEgg();
//                if (goldenEgg != null) {
//                    currentLocation.addItem(goldenEgg);
//                    //System.out.println("A Golden Egg has been produced at: " + currentLocation);
//                } else {
//                    System.out.println("Error: GoldenEgg is null.");
//                }
//            }
////
////            // Search for an actor with Status.FOLLOWABLE in the surrounding 8 tiles
////            int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
////            int[] dy = {0, 1, 1, 1, 0, -1, -1, -1};
//
//            for (Exit exit : ) {
////                int newX = currentLocation.x() + dx[i];
////                int newY = currentLocation.y() + dy[i];
//
//                // Ensure the coordinates are within bounds
//                if (map.getXRange().contains(newX) && map.getYRange().contains(newY)) {
//                    Location surroundingLocation = map.at(newX, newY);
//                    Actor actorAtLocation = surroundingLocation.getActor();
//
//
//                    if (actorAtLocation != null && actorAtLocation.hasCapability(Status.FOLLOWABLE)) {
//                        String targetActorName= actorAtLocation.getClass().getSimpleName();
//                        System.out.println(" Found Target actor: " + targetActorName);
//
//                        // If beetle has been following for 5 turns, stop and produce an egg
//                        if (followTurns >= 5) {
//                            followTurns = 0;  // Reset counter after producing an egg
//                            Egg goldenEgg = produceEgg();
//                            if (goldenEgg != null) {
//                                currentLocation.addItem(goldenEgg);
//                                //System.out.println("A Golden Egg has been produced at: " + currentLocation);
//                            } else {
//                                System.out.println("Error: GoldenEgg is null.");
//                            }
//                        }
//
//                        FollowBehaviour followBehaviour = new FollowBehaviour(actorAtLocation);
//                        Action followAction = followBehaviour.getAction(this, map);
//                        if (followAction != null) {
//                            followTurns++;  // Increment counter if following
//                            System.out.println("Following actor: " + actorAtLocation + "follow turn" + followTurns);
//                            return followAction;
//                        }
//                    }
//                }
//            }
//        } else {
//            System.out.println("Error: GoldenBeetle's location is null.");
//        }
//
//        // If no actor is found to follow, wander
//        WanderBehaviour wanderBehaviour = new WanderBehaviour();
//        return wanderBehaviour.getAction(this, map);
//    }
//
//    // Method to produce egg
//    @Override
//    public Egg produceEgg() {
//        return new GoldenEgg("GoldenEgg", '0', true);
//    }
}
