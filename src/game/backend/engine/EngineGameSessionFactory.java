package game.backend.engine;

import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Guts;
import game.actors.Kale;
import game.actors.Player;
import game.actors.Sellen;
import game.creatures.BedOfChaos;
import game.creatures.GoldenBeetle;
import game.creatures.OmenSheep;
import game.creatures.SpiritGoat;
import game.items.Talisman;
import game.items.Teleport;
import game.lands.Blight;
import game.lands.Bloodrose;
import game.lands.Floor;
import game.lands.Inheritree;
import game.lands.Soil;
import game.lands.Wall;

import java.util.Arrays;
import java.util.List;

public class EngineGameSessionFactory {
    public EngineGameSession createSession() {
        World world = new World(new Display());
        FancyGroundFactory groundFactory = new FancyGroundFactory(new Blight(), new Wall(), new Floor(), new Soil());

        List<String> valleyMap = Arrays.asList(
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

        GameMap valley = new GameMap("Valley of the Inheritree", groundFactory, valleyMap);
        world.addGameMap(valley);

        List<String> limveldMap = Arrays.asList(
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
        GameMap limveld = new GameMap("Limveld", groundFactory, limveldMap);
        world.addGameMap(limveld);

        Teleport valleyTeleport = new Teleport("Teleport Circle", 'A', false);
        valleyTeleport.addTeleportAction(new edu.monash.fit2099.engine.actions.MoveActorAction(limveld.at(1, 12), "Limveld"));
        valley.at(14, 12).addItem(valleyTeleport);

        Teleport limveldTeleport = new Teleport("Teleport Circle Limveld", 'A', false);
        limveldTeleport.addTeleportAction(new edu.monash.fit2099.engine.actions.MoveActorAction(valley.at(14, 12), "to Valley"));
        limveld.at(1, 12).addItem(limveldTeleport);

        Player player = new Player("Farmer", '@', 100, new BaseActorAttribute(200));
        world.addPlayer(player, valley.at(23, 10));

        valley.addActor(new OmenSheep("Omen sheep", 'm', 75, 15, false), valley.at(23, 13));
        valley.addActor(new SpiritGoat("Spirit goats", 'y', 50, 10, false), valley.at(24, 14));
        valley.addActor(new GoldenBeetle("Golden Beetle", 'b', 25, false), valley.at(23, 14));
        valley.addActor(new Sellen("Sellen", 's', 150, false), valley.at(19, 14));
        valley.addActor(new Kale("Kale", 'k', 200, false), valley.at(15, 10));
        valley.addActor(new Guts("Guts", 'g', 500, false), valley.at(10, 7));
        limveld.addActor(new BedOfChaos("Bed of Chaos", 'T', 1000, false), limveld.at(8, 7));

        player.addItemToInventory(Inheritree.createInheritreeSeed());
        player.addItemToInventory(Bloodrose.createBloodroseSeed());
        valley.at(24, 11).addItem(new Talisman());

        limveld.addActor(new OmenSheep("Omen sheep", 'm', 75, 15, true), limveld.at(1, 1));
        limveld.addActor(new SpiritGoat("Spirit goat", 'y', 50, 10, true), limveld.at(3, 4));
        limveld.addActor(new GoldenBeetle("Golden Beetle", 'b', 25, true), limveld.at(2, 9));

        world.initializeLastActions();
        return new EngineGameSession(world);
    }
}
