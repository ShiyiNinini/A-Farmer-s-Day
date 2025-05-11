package game;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.DropAction;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;
import game.creature.GoldenBeetle;
import game.land.LandStatus;

public class GoldenEgg extends Egg{
    private boolean isOnBlight = false;
    private boolean isPickedUp = false;
    /***
     * Constructor.
     * @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public GoldenEgg(String name, char displayChar, boolean portable) {
        super("GoldenEgg", '0',true);
    }

    @Override
    public PickUpAction getPickUpAction(Actor actor) {
        isPickedUp = true;

        PickUpAction pickUpAction = new PickUpAction(this);
        return pickUpAction;

    }

    @Override
    public DropAction getDropAction(Actor actor) {
        // Allow the GoldenEgg to be dropped
        return new DropAction(this);
    }



    @Override
    public void tick(Location currentLocation) {
        if (isPickedUp) {

            return;
        }

        if (!isOnBlight && currentLocation.getGround().hasCapability(Status.CURSED)) {
            //System.out.println("Golden Egg in Blight.");
            isOnBlight = true;
            hatch(currentLocation);
        } else {
            // Check surrounding tiles for CURSED status
            int[] dx = {-1, -1, 0, 1, 1, 1, 0, -1};
            int[] dy = {0, 1, 1, 1, 0, -1, -1, -1};

            for (int i = 0; i < 8; i++) {
                int newX = currentLocation.x() + dx[i];
                int newY = currentLocation.y() + dy[i];

                // Ensure the surrounding location is within the bounds of the map
                if (currentLocation.map().getXRange().contains(newX) && currentLocation.map().getYRange().contains(newY)) {
                    // Get the surrounding location (make sure it's valid)
                    Location surroundingLocation = currentLocation.map().at(newX, newY);

                    // Check if the surrounding tile has CURSED status
                    if (surroundingLocation.getGround().hasCapability(Status.CURSED)) {
                        //System.out.println("Golden Egg in surrounding CURSED area.");
                        hatch(currentLocation);  // Hatch the egg if any surrounding tile is CURSED
                        break;  // Exit the loop after hatching
                    }
                }
            }
        }
    }





    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        //ll

        return new ActionList();
    }

    @Override
    public ActionList allowableActions(Actor otherActor, Location location) {
        ActionList actions = new ActionList();
        if (otherActor.hasCapability(Status.FARMER) && otherActor.getItemInventory().contains(this)) {
            actions.add(new ConsumeAction(this));
        }

        return  actions;
    }

    @Override
    public void hatch(Location currentLocation){
        // Check if the location already contains an actor
        if (currentLocation.getActor() != null) {
            //System.out.println("There is already an actor in this location. Cannot hatch the egg.");
            return;
        }
        GoldenBeetle goldenBeetle = new GoldenBeetle("GoldenBeetle", 'b', 25, 5);  // Adjust parameters as needed
        //System.out.println("The Golden Egg has hatched into a GoldenBeetle!");

        // Add the GoldenBeetle to the current location
        currentLocation.addActor(goldenBeetle);


    }


    }



