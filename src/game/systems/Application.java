package game.systems;

import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Guts;
import game.actors.Kale;
import game.actors.Player;
import game.actors.Sellen;
import game.creatures.GoldenBeetle;
import game.creatures.BedOfChaos;
import game.creatures.OmenSheep;
import game.creatures.SpiritGoats;
import game.items.Teleport;
import game.lands.Bloodrose;
import game.lands.Inheritree;
import game.items.Talisman;
import game.lands.Blight;
import game.lands.Floor;
import game.lands.Soil;
import game.lands.Wall;

import java.util.Arrays;
import java.util.List;

/**
 * The main class to setup and run the game.
 * @author Adrian Kristanto
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(),
                new Wall(), new Floor(), new Soil());
        GameMap gameMap;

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

        gameMap = new GameMap("Valley of the Inheritree", groundFactory, map);
        world.addGameMap(gameMap);

        //Limveld Map
        List<String> Limveldmap = Arrays.asList(
                ".............xxxx",
                "..............xxx",
                "................x",
                ".................",
                "................x",
                "...............xx",
                "..............xxx",
                "..............xxx",
                "..............xxx",
                ".............xxxx",
                ".............xxxx",
                "....xxx.....xxxxx",
                "....xxxx...xxxxxx");
        GameMap Limveld = new GameMap("Limveld", groundFactory, Limveldmap);
        world.addGameMap(Limveld);

        // BEHOLD, ELDEN THING!
        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        //Teleportation Circle at the Valley of Inheitree
        Teleport teleportCircle = new Teleport("Teleport Circle",'A',false);
        teleportCircle.addTeleportAction(new MoveActorAction(Limveld.at(1,12),"Limveld"));
        gameMap.at(14,12).addItem(teleportCircle);

        //Teleportation Circle at Limveld
        Teleport teleportCircleLimveld = new Teleport("Teleport Circle Livelend",'A',false);
        teleportCircleLimveld.addTeleportAction(new MoveActorAction(gameMap.at(14,12)," to Valley !"));
        Limveld.at(1,12).addItem(teleportCircleLimveld);

        //Create player information.
        Player player = new Player("Farmer", '@', 100, new BaseActorAttribute(200));
        world.addPlayer(player, gameMap.at(23, 10));


        //Create omen sheep information.
        OmenSheep omenSheep = new OmenSheep("Omen sheep", 'm', 75,15,false);
        gameMap.addActor(omenSheep, gameMap.at(23, 13));


        //Create spiritGoats information.
        SpiritGoats spiritGoats = new SpiritGoats("Spirit goats", 'y', 50, 10,false);
        gameMap.addActor(spiritGoats, gameMap.at(24, 14));

        //Create GoldenBeetle information
        GoldenBeetle goldenBeetle = new GoldenBeetle("Golden Beetle",'b',25,false);
        gameMap.addActor(goldenBeetle, gameMap.at(23,14));

        //Create Sellen information.
        Sellen sellen = new Sellen("Sellen", 's', 150,false);
        gameMap.addActor(sellen, gameMap.at(19, 14));

        //Create Kale information.
        Kale kale = new Kale("Kale", 'k', 200,false);
        gameMap.addActor(kale, gameMap.at(15, 10));

        //Create Guts information.
        Guts guts = new Guts("Guts", 'g', 500, false);
        gameMap.addActor(guts, gameMap.at(10, 7));

        //Create Limveld information.
        BedOfChaos bedOfChaos = new BedOfChaos("Bed of Chaos", 'T', 1000, false);
        gameMap.addActor(bedOfChaos, Limveld.at(8, 7));

        //Add Inheritree Seed and Bloodrose Seed to inventory.
        player.addItemToInventory(Inheritree.createInheritreeSeed());
        player.addItemToInventory(Bloodrose.createBloodroseSeed());
//        player.addItemToInventory(AppleTree.createAppleSeed());

//        Axe axe = new Axe();
//        player.addItemToInventory(axe);
//
//        WateringCan wateringCan = new WateringCan();
//        player.addItemToInventory(wateringCan);

        // game setup
        gameMap.at(24, 11).addItem(new Talisman());

        //Creatures of Limveld : Omensheep
        OmenSheep omenSheep1= new OmenSheep("Omen sheep", 'm', 75,15,true);
        Limveld.addActor(omenSheep1, Limveld.at(1, 1));

        //Creatures of Limveld: Spirit Goat
        SpiritGoats spiritGoats1 = new SpiritGoats("Spirit goats", 'y', 50, 10,true);
        Limveld.addActor(spiritGoats1, Limveld.at(3, 4));

        //Creatures of Limveld : Golden Beetle
        GoldenBeetle goldenBeetle1 = new GoldenBeetle("Golden Beetle",'b',25,true);
        Limveld.addActor(goldenBeetle1, Limveld.at(2,9));

        world.run();
    }
}
