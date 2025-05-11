package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;


import game.ConsumeAction;
import game.FollowBehaviour;
import game.action.Ability;
import game.action.ListenToAction;
import game.system.FancyMessage;
import game.weapon.BareFist;

import java.util.List;


/**
 * Class representing the Player.
 * The Player is an actor that can be controlled by the user.
 * It have health points, stamina, and various capabilities including the ability to plant seeds.
 * When the player's health points reach zero, the game ends.
 * @author Adrian Kristanto
 */
public class Player extends Actor {
    /**
     * Constructor.
     * Creates a new Player with the given name, display character, hit points, and stamina.
     * The Player is initialized with HOSTILE_TO_ENEMY capability, a bare fist weapon,
     * and the ability to plant seeds.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     * @param stamina     Player's starting stamina attribute
     */
    public Player(String name, char displayChar, int hitPoints, ActorAttribute<Integer> stamina) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.setIntrinsicWeapon(new BareFist());
        this.addAttribute(BaseActorAttributes.STAMINA, stamina);
        this.addCapability(Status.FARMER);
        this.addCapability(Status.FOLLOWABLE);


    }

    /**
     * Returns a string representation of the Player.
     * Includes the player's name, current health points, maximum health points,
     * current stamina, and maximum stamina.
     *
     * @return A string describing the player's current state
     */
    @Override
    public String toString(){
        return name + " HP: " +
                this.getAttribute(BaseActorAttributes.HEALTH) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.HEALTH) + ", Stamina: " +
                this.getAttribute(BaseActorAttributes.STAMINA) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.STAMINA);
    }

    /**
     * Determines the action to be performed in the current turn.
     * Displays the player's current state, handles multi-turn actions,
     * checks if the player is conscious, and shows the action menu.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the action to be performed
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        display.println(toString());



        // When health points reaches 0 player will be non-conscious, then print died message and exit program
        if (!this.isConscious()) {
            display.println(FancyMessage.YOU_DIED);
            System.exit(0);
        }

        display.println("Inventory: ");
        display.println("--------------------------------------");
        List<Item> inventory = this.getItemInventory();
        if (inventory.isEmpty()) {
            display.println("(Inventory is empty)");
        } else {
            int count = 1;
            for (Item item : inventory) {
                display.println("(" + count + ") " + item);
                count++;
            }
        }
        display.println("--------------------------------------");


        for(Item item : inventory) {
            if(item.getDisplayChar()=='0'){
                actions.add(new ConsumeAction(item));
            }
        }

        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();





        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }




}

