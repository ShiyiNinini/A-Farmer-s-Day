package game;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperations;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Player;
import game.actors.Status;
import game.creature.GoldenBeetle;

public class ConsumeAction extends Action {
    private Actor target;
    private String direction;
    private GameMap map;


    private Item targetItem;
    private Location location;


    public ConsumeAction(Actor target, String direction, GameMap map) {
        this.target=target;
        this.direction = direction;
        this.map = map;
    }

    public ConsumeAction( Item targetItem) {
        this.targetItem = targetItem;

    }


    @Override
    public String execute(Actor actor, GameMap map) {
        if(targetItem!=null && targetItem.getClass()== GoldenEgg.class){
            actor.modifyAttribute(BaseActorAttributes.STAMINA, ActorAttributeOperations.INCREASE,20);
            actor.removeItemFromInventory(targetItem);
            System.out.println("Golden has been consumed and removed from Farmer's inventory");

        }
        else{
            if(targetItem== null && target.getClass()== GoldenBeetle.class ){
                actor.heal(15);
                actor.addBalance(1000);
                map.removeActor(target);
                System.out.println("Farmer Healed by 15 points and 100O runes added to their balance ");


                }






            }





        return actor +"";
    }

    @Override
    public String menuDescription(Actor actor) {
        if (targetItem == null) {
            return actor + " consume this " + target;
        }
        else {
            return actor+ " consume this  "+ targetItem;
        }

    }
}
