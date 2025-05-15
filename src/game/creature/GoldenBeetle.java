package game.creature;

import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.action.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;

import game.actors.NPC;
import game.actors.Status;
import game.item.GoldenEgg;


public class GoldenBeetle extends NPC implements ProduceAbility, ConsumeAbility {
    private int turnCount= 0;
    private static final int MAX_TURN_COUNT = 5;
    private Actor followTarget;
    private boolean isFollowing = false;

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
        Location currentLocation = map.locationOf(this);

        // First check if we can produce an egg
        if (this.offSpring(this, currentLocation)) {
            this.canProduction(this, currentLocation);
            return new DoNothingAction();
        }

        // If we're already following someone, continue following
        if (isFollowing && followTarget != null && map.contains(followTarget)) {
            FollowBehaviour followBehaviour = new FollowBehaviour(followTarget);
            Action followAction = followBehaviour.getAction(this, map);
            if (followAction != null) {
                return followAction;
            }
        }

        // Check surrounding exits for followable actors
        for (Exit exit : currentLocation.getExits()) {
            Location destination = exit.getDestination();
            if (map.isAnActorAt(destination)) {
                Actor actor = map.getActorAt(destination);
                // Check if the actor is a Farmer
                if (actor.hasCapability(Status.FOLLOWABLE)) {
                    followTarget = actor;
                    isFollowing = true;
                    FollowBehaviour followBehaviour = new FollowBehaviour(followTarget);
                    Action followAction = followBehaviour.getAction(this, map);
                    if (followAction != null) {
                        return followAction;
                    }
                }
            }
        }

        // If no followable actor found and not following, do default action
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
            actor.modifyAttribute(BaseActorAttributes.HEALTH, ActorAttributeOperations.INCREASE, 15);
            actor.addBalance(100);
            return actor + " consume golden beetle, so stamina increase 20";
        }
        return actor + "don't consumes omen golden beetle";
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actionList = super.allowableActions(otherActor, direction, map);
        actionList.add(new ConsumeAction(this));
        return actionList;
    }
}
