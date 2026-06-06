
import java.util.*;

public class Main1 {

    public static void main(String[] args) {

        System.out.println("===== DESIGN PATTERN DEMO =====\n");

        //------------------------------------------------
        // 1. CREATE CORE SYSTEM OBJECTS
        //------------------------------------------------

        PrototypeRegistry registry = new PrototypeRegistry();
        UnitFactory factory = new UnitFactory(registry);

        Grid grid = new Grid(7,7);

        TurnManager turnManager = new TurnManager();
        BattleSystem battleSystem = new BattleSystem();

        GameManager.initialize(
                grid,
                new ArrayList<>(),
                turnManager,
                battleSystem,
                registry,
                factory
        );

        GameManager game = GameManager.get_instance();

        //------------------------------------------------
        // 2. SINGLETON DEMONSTRATION
        //------------------------------------------------

        System.out.println("===== SINGLETON TEST =====");

        GameManager g1 = GameManager.get_instance();
        GameManager g2 = GameManager.get_instance();

        System.out.println("Instance 1 Hash: " + g1.hashCode());
        System.out.println("Instance 2 Hash: " + g2.hashCode());

        if(g1 == g2)
            System.out.println("Singleton confirmed: Only ONE GameManager exists.\n");


        //------------------------------------------------
        // 3. CREATE TYPE OBJECTS
        //------------------------------------------------

        System.out.println("===== TYPE OBJECT CREATION =====");

        UnitType knight = new UnitType("Knight",150,25,4,1,0.85,10);
        UnitType archer = new UnitType("Archer",100,20,5,3,0.75,10);
        UnitType goblin = new UnitType("Goblin",90,18,6,1,0.80,10);
        UnitType troll = new UnitType("Troll",180,30,2,1,0.65,10);
        UnitType dragon = new UnitType("Dragon",250,40,3,2,0.70,20);

        System.out.println("Types created:");
        System.out.println("Knight, Archer, Goblin, Troll, Dragon\n");


        //------------------------------------------------
        // 4. REGISTER PROTOTYPES
        //------------------------------------------------

        System.out.println("===== PROTOTYPE REGISTRATION =====");

        registry.register_Prototype("knight_proto",
                new Archer("KnightPrototype",knight.get_Maxhealth(),10,new Position(0,0),knight));

        registry.register_Prototype("archer_proto",
                new Archer("ArcherPrototype",archer.get_Maxhealth(),10,new Position(0,0),archer));

        registry.register_Prototype("goblin_proto",
                new Goblin("GoblinPrototype",goblin.get_Maxhealth(),10,new Position(0,0),goblin));

        registry.register_Prototype("troll_proto",
                new Goblin("TrollPrototype",troll.get_Maxhealth(),10,new Position(0,0),troll));

        registry.register_Prototype("dragon_proto",
                new Dragon("DragonPrototype",dragon.get_Maxhealth(),20,new Position(0,0),dragon));

        System.out.println("5 prototypes registered.\n");


        //------------------------------------------------
        // 5. FACTORY CREATES UNITS
        //------------------------------------------------

        System.out.println("===== FACTORY + PROTOTYPE CLONING =====");

        Unit knight1 = factory.create_Character("knight_proto");
        Unit knight2 = factory.create_Character("knight_proto");

        Unit archer1 = factory.create_archer("archer_proto");

        Unit goblin1 = factory.create_goblin("goblin_proto");
        Unit goblin2 = factory.create_goblin("goblin_proto");

        Unit troll1 = factory.create_goblin("troll_proto");

        Unit dragon1 = factory.create_dragon("dragon_proto");

        System.out.println("Units cloned from prototypes.\n");


        //------------------------------------------------
        // 6. ADD UNITS TO GAME
        //------------------------------------------------

        game.add_unit(knight1);
        game.add_unit(knight2);
        game.add_unit(archer1);

        game.add_unit(goblin1);
        game.add_unit(goblin2);
        game.add_unit(troll1);
        game.add_unit(dragon1);


        //------------------------------------------------
        // 7. PLACE UNITS ON GRID
        //------------------------------------------------

        grid.place_unit(knight1,new Position(0,0));
        grid.place_unit(knight2,new Position(1,0));
        grid.place_unit(archer1,new Position(2,0));

        grid.place_unit(goblin1,new Position(6,6));
        grid.place_unit(goblin2,new Position(5,6));
        grid.place_unit(troll1,new Position(4,6));
        grid.place_unit(dragon1,new Position(3,6));


        printGrid(game);


        //------------------------------------------------
        // 8. START BATTLE
        //------------------------------------------------

        System.out.println("\n===== BATTLE START =====");

        turnManager.sortunitsby_speed();

        int turn = 1;
        int MAX_TURNS = 20;

        Random rand = new Random();

        while(turn <= MAX_TURNS){

            System.out.println("\n--- TURN " + turn + " ---");

            Unit attacker = turnManager.next_turn();

            if(attacker == null){
                break;
            }

            if(attacker.get_Currenthealth() <= 0){
                turn++;
                continue;
            }

            Unit target = findTarget(turnManager.get_units(),attacker,rand);

            if(target == null){
                System.out.println("Battle finished. No enemies left.");
                break;
            }

            System.out.println(
                    attacker.get_Type().get_Name() +
                    " (" + attacker.get_Currenthealth() + " HP)" +
                    " at (" + attacker.get_Position().get_x() +
                    "," + attacker.get_Position().get_y() + ")" +
                    " targets " +
                    target.get_Type().get_Name()
            );

            if(battleSystem.can_attack(attacker,target)){

                int before = target.get_Currenthealth();

                battleSystem.perform_attack(attacker,target);

                int after = target.get_Currenthealth();

                int damage = before - after;

                if(damage > 0){

                    System.out.println("Damage dealt: " + damage);
                    System.out.println(target.get_Type().get_Name() +
                            " HP remaining: " + after);

                    if(after <= 0){

                        System.out.println(
                                attacker.get_Type().get_Name() +
                                " has slain " +
                                target.get_Type().get_Name() + "!"
                        );
                    }
                }

            } else {

                moveToward(game,attacker,target);

                System.out.println(
                        attacker.get_Type().get_Name() +
                        " moves to (" +
                        attacker.get_Position().get_x() +
                        "," +
                        attacker.get_Position().get_y() +
                        ")"
                );
            }

            printGrid(game);

            turn++;
        }

        System.out.println("\n===== BATTLE ENDED =====");
    }



    //------------------------------------------------
    // TARGET SELECTION
    //------------------------------------------------

    static Unit findTarget(List<Unit> units, Unit attacker, Random rand){

        List<Unit> possible = new ArrayList<>();

        for(Unit u : units){

            if(u != attacker && u.get_Currenthealth() > 0){
                possible.add(u);
            }
        }

        if(possible.isEmpty())
            return null;

        return possible.get(rand.nextInt(possible.size()));
    }


    //------------------------------------------------
    // MOVE TOWARD TARGET
    //------------------------------------------------

    static void moveToward(GameManager game, Unit unit, Unit target){

        Position c = unit.get_Position();
        Position e = target.get_Position();

        int nx = c.get_x();
        int ny = c.get_y();

        if(e.get_x() > c.get_x()) nx++;
        else if(e.get_x() < c.get_x()) nx--;

        if(e.get_y() > c.get_y()) ny++;
        else if(e.get_y() < c.get_y()) ny--;

        game.get_Grid().move_unit(unit,new Position(nx,ny));
    }



    //------------------------------------------------
    // GRID PRINT
    //------------------------------------------------

    static void printGrid(GameManager game){

        int size = 7;

        char[][] map = new char[size][size];

        for(int i=0;i<size;i++)
            for(int j=0;j<size;j++)
                map[i][j]='.';

        for(Unit u : game.get_Turnmanager().get_units()){

            if(u.get_Currenthealth() <= 0)
                continue;

            int x = u.get_Position().get_x();
            int y = u.get_Position().get_y();

            map[y][x] = u.get_Type().get_Name().charAt(0);
        }

        System.out.println("\nGRID:");

        for(int i=0;i<size;i++){

            for(int j=0;j<size;j++)
                System.out.print(map[i][j] + " ");

            System.out.println();
        }
    }
}