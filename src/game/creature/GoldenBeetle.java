package game.creature;


import edu.monash.fit2099.engine.actors.Actor;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;


import game.GoldenEgg;
import game.action.*;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;


import game.actors.Status;




public class GoldenBeetle extends Creature implements ProduceAbility,ConsumeAbility {
    private int turnCounter;

    /**
     * Constructor for the Creature class.
     * Initializes a creature with a name, display character, hit points, and game time.
     *
     * @param name        the name of the Creature
     * @param displayChar the character that will represent the Creature in the display
     * @param hitPoints   the Creature's starting hit points
     */
    public GoldenBeetle(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addCapability(Ability.IMMUNE);

    }

    @Override
    public Action playTurn (ActionList actions, Action lastAction, GameMap map, Display display){
        Location currentlocation= map.locationOf(this);
        System.out.println(currentlocation);
        if(currentlocation.containsAnActor() && currentlocation.getActor().hasCapability(Ability.IMMUNE)){
            Actor actor = currentlocation.getActor();
            if(offSpring(actor, currentlocation)){
                canProduction(actor, currentlocation);
                System.out.println("GOLDEN EGG HAS LAID EGG");
            }


        }




        return super.playTurn(actions, lastAction, map, display);


    }




    @Override
    public boolean offSpring(Actor actor, Location location) {
        turnCounter++;
        int maxTurns = 5;
        if(turnCounter>= maxTurns){
            turnCounter=0;
            return true;
        }

        return false;
    }

    @Override
    public String canProduction(Actor actor, Location location) {
        if (this.offSpring(actor, location)) {
            GoldenEgg goldenEgg = new GoldenEgg();
            location.addItem(goldenEgg);
            return actor + " laid an Golden egg.";
        }

        return actor + " is busy following.";
    }



    //Determines whether this Creature or Egg can be consumed
    @Override
    public boolean ifConsume(Actor actor, Location location) {
        for (Exit exit : location.getExits()) {
            Location surroundingLocations= exit.getDestination();

            if (surroundingLocations.containsAnActor() && surroundingLocations.getActor().hasCapability(Status.FARMER)) {
                Actor farmer = surroundingLocations.getActor();
                return true;


            }
        }

        return false;
    }

    //The effects after consuming this entity
    @Override
    public String canConsume(Actor actor, Location location) {
        if (ifConsume(actor, location)) {
            actor.heal(15);
            actor.addBalance(1000);

        }
        return actor + " consumed Golden Beetle and healed by 15 points and gained 1000 runes " ;
    }

    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList(); // Create a new list of actions
        actions.add(new ProduceAction(this));
        actions.add(new ConsumeAction(this));// Add the produce action to the list
        return super.allowableActions(otherActor, direction, map); // Return the allowed actions from the parent class
    }
}
