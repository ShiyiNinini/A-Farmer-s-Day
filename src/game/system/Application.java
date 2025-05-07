package game.system;

import java.util.Arrays;
import java.util.List;


import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Kale;
import game.actors.Sellen;
import game.creature.OmenSheep;
import game.actors.Player;
import game.creature.SpiritGoats;
import game.item.BloodroseSeed;
import game.item.InheritreeSeed;
import game.item.Talisman;
import game.land.Blight;
import game.land.Floor;
import game.land.Soil;
import game.land.Wall;

/**
 * The main class to setup and run the game.
 * @author Adrian Kristanto
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(),
                new Wall(), new Floor(), new Soil());

        List<String> map = Arrays.asList(
                "xxxx...xxxxxxxxxxxxxxxxxxxxxxx........xx",
                "xxx.....xxxxxxx..xxxxxxxxxxxxx.........x",
                "..........xxxx....xxxxxxxxxxxxxx.......x",
                "....xxx...........xxxxxxxxxxxxxxx.....xx",
                "...xxxxx...........xxxxxxxxxxxxxx.....xx",
                "...xxxxxxxxxx.......xxxxxxxx...xx......x",
                "....xxxxxxxxxx........xxxxxx...xxx......",
                "....xxxxxxxxxxx.........xxx....xxxx.....",
                "....xxxxxxxxxxx................xxxx.....",
                "...xxxx...xxxxxx.....#####.....xxx......",
                "...xxx....xxxxxxx....#___#.....xx.......",
                "..xxxx...xxxxxxxxx...#___#....xx........",
                "xxxxx...xxxxxxxxxx...##_##...xxx.......x",
                "xxxxx..xxxxxxxxxxx.........xxxxx......xx",
                "xxxxx..xxxxxxxxxxxx.......xxxxxx......xx");

        GameMap gameMap = new GameMap("Valley of the Inheritree", groundFactory, map);
        world.addGameMap(gameMap);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        //Created player information.
        Player player = new Player("Farmer", '@', 100, new BaseActorAttribute(200));
        world.addPlayer(player, gameMap.at(23, 10));

        OmenSheep omenSheep = new OmenSheep("Omen sheep", 'm', 75,15);
        gameMap.addActor(omenSheep, gameMap.at(23, 13));

        //Created spiritGoats information.
        SpiritGoats spiritGoats = new SpiritGoats("Spirit goats", 'y', 50, 10);
        gameMap.addActor(spiritGoats, gameMap.at(23, 14));

        Sellen sellen = new Sellen();
        gameMap.addActor(sellen, gameMap.at(23, 12));

        Kale kale = new Kale();
        gameMap.addActor(kale, gameMap.at(23, 11));

        //Add Inheritree Seed and Bloodrose Seed to inventory.
        player.addItemToInventory(new InheritreeSeed());
        player.addItemToInventory(new BloodroseSeed());

        // game setup
        gameMap.at(24, 11).addItem(new Talisman());

        world.run();
    }
}
