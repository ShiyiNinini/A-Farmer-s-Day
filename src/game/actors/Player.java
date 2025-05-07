package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.displays.Menu;
import game.action.Ability;
import game.action.AttackAction;
import game.weapon.BareFist;
import game.system.FancyMessage;

/**
 * Class representing the Player in the game.
 * The Player is the main character controlled by the user, with health and stamina attributes.
 * The Player can perform various actions and interact with the game world.
 *
 * @author Adrian Kristanto
 */
public class Player extends Actor{

    /**
     * Constructor for the Player class.
     * Initializes the player with a name, display character, health points, and stamina.
     * Sets the player as hostile to enemies and equips them with bare fists as a default weapon.
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     * @param stamina     Player's stamina attribute
     */
    public Player(String name, char displayChar, int hitPoints, ActorAttribute<Integer> stamina) {
        super(name, displayChar, hitPoints);
        this.addCapability(Status.HOSTILE_TO_ENEMY);
        this.setIntrinsicWeapon(new BareFist());
        this.addAttribute(BaseActorAttributes.STAMINA, stamina);
    }

    /**
     * Returns a string representation of the player's current status.
     * Includes the player's name, current and maximum health points, and current and maximum stamina.
     *
     * @return a string containing the player's name and status information
     */
    @Override
    public String toString(){
        return name + " HP(" +
                this.getAttribute(BaseActorAttributes.HEALTH) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.HEALTH) +
                ")" + " Stamina(" +
                this.getAttribute(BaseActorAttributes.STAMINA) + "/" +
                this.getAttributeMaximum(BaseActorAttributes.STAMINA) + ")";
    }

    /**
     * Handles the player's turn in the game.
     * Displays the player's current status and processes available actions.
     * If the player's health reaches 0, displays a death message.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the Action to be performed
     */

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {

        display.println(toString());

        if (lastAction.getNextAction() != null)
            return lastAction.getNextAction();

        if (this.getAttribute(BaseActorAttributes.HEALTH) == 0){
            display.println(FancyMessage.YOU_DIED);
        }

        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }
}
