//
//import java.util.*;
//
//public class Main2 {
//
//    static Random rand = new Random();
//
//    public static void main(String[] args) {
//
//        System.out.println("========= GAME START =========");
//
//        GameManager g1 = GameManager.get_instance();
//        GameManager g2 = GameManager.get_instance();
//
//        System.out.println("Singleton check:");
//        System.out.println("Instance1 hash: " + g1.hashCode());
//        System.out.println("Instance2 hash: " + g2.hashCode());
//
//        GameManager game = g1;
//
//        game.initializ_Grid(7,7);
//
//        //------------------------------------------------
//        // TYPE OBJECTS
//        //------------------------------------------------
//
//        UnitType warrior = new UnitType("Warrior",120,20,5,1,0.85,10);
//        UnitType archer = new UnitType("Archer",80,15,7,3,0.80,8);
//        UnitType knight = new UnitType("Knight",150,25,4,1,0.90,12);
//        UnitType mage = new UnitType("Mage",70,30,6,3,0.75,7);
//        UnitType assassin = new UnitType("Assassin",90,18,10,1,0.88,9);
//
//        UnitType goblin = new UnitType("Goblin",60,10,8,1,0.70,6);
//        UnitType orc = new UnitType("Orc",130,22,4,1,0.75,11);
//        UnitType skeleton = new UnitType("Skeleton",75,14,5,1,0.65,7);
//        UnitType dragon = new UnitType("Dragon",250,40,3,2,0.90,20);
//        UnitType troll = new UnitType("Troll",180,28,3,1,0.70,15);
//
//        //------------------------------------------------
//        // PROTOTYPES
//        //------------------------------------------------
//
//        PrototypeRegistry reg = game.get_Prototyperegistry();
//
//        reg.register_Prototype("warrior",new Unit("WProto",120,10,new Position(0,0),warrior));
//        reg.register_Prototype("archer",new Unit("AProto",80,10,new Position(0,0),archer));
//        reg.register_Prototype("knight",new Unit("KProto",150,10,new Position(0,0),knight));
//        reg.register_Prototype("mage",new Unit("MProto",70,10,new Position(0,0),mage));
//        reg.register_Prototype("assassin",new Unit("ASProto",90,10,new Position(0,0),assassin));
//
//        reg.register_Prototype("goblin",new Unit("GProto",60,10,new Position(0,0),goblin));
//        reg.register_Prototype("orc",new Unit("OProto",130,10,new Position(0,0),orc));
//        reg.register_Prototype("skeleton",new Unit("SProto",75,10,new Position(0,0),skeleton));
//        reg.register_Prototype("dragon",new Unit("DProto",250,10,new Position(0,0),dragon));
//        reg.register_Prototype("troll",new Unit("TProto",180,10,new Position(0,0),troll));
//
//        System.out.println("10 prototypes registered.");
//
//        //------------------------------------------------
//        // FACTORY CREATION
//        //------------------------------------------------
//
//        UnitFactory factory = game.get_Unitfactory();
//
//        Unit w = factory.create_Character("warrior");
//        Unit a = factory.create_Character("archer");
//        Unit k = factory.create_Character("knight");
//        Unit m = factory.create_Character("mage");
//        Unit as = factory.create_Character("assassin");
//
//        Unit g = factory.create_Monster("goblin");
//        Unit o = factory.create_Monster("orc");
//        Unit s = factory.create_Monster("skeleton");
//        Unit d = factory.create_Monster("dragon");
//        Unit t = factory.create_Monster("troll");
//
//        System.out.println("Factory created 10 units.\n");
//
//        //------------------------------------------------
//        // PLACE UNITS
//        //------------------------------------------------
//
//        place(game,w,0,0);
//        place(game,a,1,0);
//        place(game,k,2,0);
//        place(game,m,3,0);
//        place(game,as,4,0);
//
//        place(game,g,0,6);
//        place(game,o,1,6);
//        place(game,s,2,6);
//        place(game,d,3,6);
//        place(game,t,4,6);
//
//        //------------------------------------------------
//        // TURN MANAGER
//        //------------------------------------------------
//
//        game.add_unit(w);
//        game.add_unit(a);
//        game.add_unit(k);
//        game.add_unit(m);
//        game.add_unit(as);
//
//        game.add_unit(g);
//        game.add_unit(o);
//        game.add_unit(s);
//        game.add_unit(d);
//        game.add_unit(t);
//
//        game.get_Turnmanager().sortunitsby_speed();
//
//        BattleSystem battle = game.get_Battlesystem();
//
//        //------------------------------------------------
//        // BATTLE LOOP
//        //------------------------------------------------
//
//        int turn = 1;
//        int MAX_TURNS = 10;
//
//        while(turn <= MAX_TURNS &&
//                teamAlive(game,false) &&
//                teamAlive(game,true)){
//
//            System.out.println("\n==============================");
//            System.out.println("TURN " + turn);
//            System.out.println("==============================");
//
//            Unit attacker = game.get_Turnmanager().next_turn();
//
//            if(attacker.get_Currenthealth() <= 0){
//                turn++;
//                continue;
//            }
//
//            Unit target = randomTarget(game,attacker);
//
//            if(target == null){
//                turn++;
//                continue;
//            }
//
//            System.out.println(attacker.get_Type().get_Name()
//                    + " at " + pos(attacker)
//                    + " targets "
//                    + target.get_Type().get_Name()
//                    + " at " + pos(target));
//
//            if(battle.can_attack(attacker,target)){
//
//                int before = target.get_Currenthealth();
//
//                battle.perform_attack(attacker,target);
//
//                int after = target.get_Currenthealth();
//
//                System.out.println("Damage dealt: " + (before-after));
//                System.out.println(target.get_Type().get_Name()
//                        + " HP now: " + after);
//
//                if(after <= 0){
//                    System.out.println(target.get_Type().get_Name()
//                            + " has fallen!");
//                }
//
//            } else {
//
//                moveToward(game,attacker,target);
//
//                System.out.println(attacker.get_Type().get_Name()
//                        + " moves to " + pos(attacker));
//            }
//
//            printBattlefield(game);
//
//            turn++;
//        }
//
//        System.out.println("\n========= BATTLE FINISHED =========");
//        System.out.println("Turns played: " + (turn-1));
//    }
//
//    //------------------------------------------------
//    // HELPERS
//    //------------------------------------------------
//
//    static void place(GameManager game,Unit u,int x,int y){
//        game.get_Grid().place_unit(u,new Position(x,y));
//    }
//
//    static String pos(Unit u){
//        return "(" + u.get_Position().get_x() +
//                "," +
//                u.get_Position().get_y() + ")";
//    }
//
//    static boolean teamAlive(GameManager game,boolean monsters){
//
//        for(Unit u: game.get_Turnmanager().get_units()){
//
//            boolean isMonster =
//                    u.get_Type().get_Name().equals("Goblin") ||
//                    u.get_Type().get_Name().equals("Orc") ||
//                    u.get_Type().get_Name().equals("Skeleton") ||
//                    u.get_Type().get_Name().equals("Dragon") ||
//                    u.get_Type().get_Name().equals("Troll");
//
//            if(isMonster==monsters && u.get_Currenthealth()>0)
//                return true;
//        }
//
//        return false;
//    }
//
//    static Unit randomTarget(GameManager game,Unit attacker){
//
//        List<Unit> candidates = new ArrayList<>();
//
//        for(Unit u : game.get_Turnmanager().get_units()){
//            if(u!=attacker && u.get_Currenthealth()>0)
//                candidates.add(u);
//        }
//
//        if(candidates.isEmpty())
//            return null;
//
//        return candidates.get(rand.nextInt(candidates.size()));
//    }
//
//    static void moveToward(GameManager game,Unit unit,Unit target){
//
//        Position c = unit.get_Position();
//        Position e = target.get_Position();
//
//        int nx=c.get_x();
//        int ny=c.get_y();
//
//        if(e.get_x()>c.get_x()) nx++;
//        else if(e.get_x()<c.get_x()) nx--;
//
//        if(e.get_y()>c.get_y()) ny++;
//        else if(e.get_y()<c.get_y()) ny--;
//
//        game.get_Grid().move_unit(unit,new Position(nx,ny));
//    }
//
//    static void printBattlefield(GameManager game){
//
//        System.out.println("\nBattlefield snapshot:");
//
//        for(Unit u: game.get_Turnmanager().get_units()){
//
//            if(u.get_Currenthealth()>0){
//
//                System.out.println(
//                        u.get_Type().get_Name()
//                        +" HP:"+u.get_Currenthealth()
//                        +" Pos:"+pos(u));
//            }
//        }
//    }
//}





//
//import java.util.*;
//
//public class Main1 {
//
//    static Scanner sc = new Scanner(System.in);
//    static Map<String, UnitType> types = new HashMap<>();
//    static Random rand = new Random();
//
//    public static void main(String[] args) {
//
////        GameManager game = GameManager.get_instance();
//
//    	PrototypeRegistry registry = new PrototypeRegistry();
//    	UnitFactory factory = new UnitFactory(registry);
//
//    	Grid grid = new Grid(7,7);
//
//    	TurnManager turnManager = new TurnManager();
//    	BattleSystem battleSystem = new BattleSystem();
//
//    	GameManager.initialize(
//    	        grid,
//    	        new ArrayList<>(),
//    	        turnManager,
//    	        battleSystem,
//    	        registry,
//    	        factory
//    	);
//
//    	GameManager game = GameManager.get_instance();
//    	
//        System.out.println("===== SINGLETON TEST =====");
//        System.out.println("Instance1: " + GameManager.get_instance().hashCode());
//        System.out.println("Instance2: " + GameManager.get_instance().hashCode());
//
//        boolean running = true;
//
//        while(running){
//
//            System.out.println("\n===== GAME MENU =====");
//            System.out.println("1 Create UnitType");
//            System.out.println("2 Register Prototype");
//            System.out.println("3 Create Unit (Factory)");
//            System.out.println("4 Place Unit");
//            System.out.println("5 Show Grid");
//            System.out.println("6 Start Battle");
//            System.out.println("0 Exit");
//
//            int choice = sc.nextInt();
//
//            switch(choice){
//
//                case 1:
//                    createType();
//                    break;
//
//                case 2:
//                    registerPrototype(game);
//                    break;
//
//                case 3:
//                    createUnit(game);
//                    break;
//
//                case 4:
//                    placeUnit(game);
//                    break;
//
//                case 5:
//                    printGrid(game);
//                    break;
//
//                case 6:
//                    runBattle(game);
//                    break;
//
//                case 0:
//                    running = false;
//                    break;
//            }
//        }
//
//        System.out.println("Game terminated.");
//    }
//
//    //------------------------------------------------
//    // CREATE TYPE
//    //------------------------------------------------
//
//    static void createType(){
//
//        System.out.print("Type name: ");
//        String name = sc.next();
//
//        System.out.print("Max health: ");
//        int hp = sc.nextInt();
//
//        System.out.print("Damage: ");
//        int dmg = sc.nextInt();
//
//        System.out.print("Speed: ");
//        int speed = sc.nextInt();
//
//        System.out.print("Range: ");
//        int range = sc.nextInt();
//
//        System.out.print("Accuracy (0-1): ");
//        double acc = sc.nextDouble();
//
//        System.out.print("Stamina: ");
//        int stamina = sc.nextInt();
//
//        UnitType type = new UnitType(name,hp,dmg,speed,range,acc,stamina);
//
//        types.put(name.toLowerCase(), type);
//
//        System.out.println("Type created: " + name);
//    }
//
//    //------------------------------------------------
//    // REGISTER PROTOTYPE
//    //------------------------------------------------
//
//    static void registerPrototype(GameManager game){
//
//        System.out.print("Prototype key: ");
//        String key = sc.next();
//
//        System.out.print("Type name: ");
//        String typeName = sc.next().toLowerCase();
//
//        UnitType type = types.get(typeName);
//
//        if(type == null){
//            System.out.println("Type not found.");
//            return;
//        }
//
////        Unit proto = new Unit(key,type.get_Maxhealth(),10,new Position(0,0),type);
//
//        System.out.println("Choose prototype class:");
//        System.out.println("1 Goblin");
//        System.out.println("2 Dragon");
//        System.out.println("3 Archer");
//
//        int choice = sc.nextInt();
//
//        Unit proto = null;
//
//        if(choice == 1)
//            proto = new Goblin(key,type.get_Maxhealth(),10,new Position(0,0),type);
//
//        else if(choice == 2)
//            proto = new Dragon(key,type.get_Maxhealth(),10,new Position(0,0),type);
//
//        else if(choice == 3)
//            proto = new Archer(key,type.get_Maxhealth(),10,new Position(0,0),type);
//        
//        
//        game.get_Prototyperegistry().register_Prototype(key,proto);
//
//        System.out.println("Prototype registered: " + key);
//    }
//
//    //------------------------------------------------
//    // CREATE UNIT USING FACTORY
//    //------------------------------------------------
//
//    static void createUnit(GameManager game){
//
//        System.out.print("Prototype key: ");
//        String key = sc.next();
//
//        System.out.println("1 Character | 2 Monster");
//        int type = sc.nextInt();
//
//        Unit unit;
//
//        if(type==1)
//            unit = game.get_Unitfactory().create_Character(key);
//        else
//            unit = game.get_Unitfactory().create_Monster(key);
//
//        if(unit == null){
//            System.out.println("Prototype not found.");
//            return;
//        }
//
//        game.add_unit(unit);
//
//        System.out.println("Unit created from prototype: " + key);
//    }
//
//    //------------------------------------------------
//    // PLACE UNIT
//    //------------------------------------------------
//
//    static void placeUnit(GameManager game){
//
//        List<Unit> units = game.get_Turnmanager().get_units();
//
//        if(units.isEmpty()){
//            System.out.println("No units available.");
//            return;
//        }
//
//        for(int i=0;i<units.size();i++)
//            System.out.println(i + " " + units.get(i).get_Type().get_Name());
//
//        System.out.print("Select unit index: ");
//        int idx = sc.nextInt();
//
//        Unit u = units.get(idx);
//
//        System.out.print("X position: ");
//        int x = sc.nextInt();
//
//        System.out.print("Y position: ");
//        int y = sc.nextInt();
//
//        game.get_Grid().place_unit(u,new Position(x,y));
//
//        System.out.println("Unit placed.");
//    }
//
//    //------------------------------------------------
//    // GRID MAP
//    //------------------------------------------------
//
//    static void printGrid(GameManager game){
//
//        int size = 7;
//
//        char[][] map = new char[size][size];
//
//        for(int i=0;i<size;i++)
//            for(int j=0;j<size;j++)
//                map[i][j]='.';
//
//        for(Unit u : game.get_Turnmanager().get_units()){
//
//            if(u.get_Currenthealth()<=0)
//                continue;
//
//            int x = u.get_Position().get_x();
//            int y = u.get_Position().get_y();
//
//            map[y][x] = u.get_Type().get_Name().charAt(0);
//        }
//
//        System.out.println("\n===== GRID =====");
//
//        for(int i=0;i<size;i++){
//
//            for(int j=0;j<size;j++)
//                System.out.print(map[i][j] + " ");
//
//            System.out.println();
//        }
//    }
//
//    //------------------------------------------------
//    // BATTLE LOOP
//    //------------------------------------------------
//
//    static void runBattle(GameManager game){
//
//        BattleSystem battle = game.get_Battlesystem();
//
//        game.get_Turnmanager().sortunitsby_speed();
//
//        int turn = 1;
//        int MAX_TURNS = 100;
//
//        while(turn <= MAX_TURNS){
//
//            System.out.println("\n=== TURN " + turn + " ===");
//
//            Unit attacker = game.get_Turnmanager().next_turn();
//
//            if(attacker.get_Currenthealth()<=0){
//                turn++;
//                continue;
//            }
//
//            Unit target = findTarget(game,attacker);
//
//            if(target == null){
//                System.out.println("No targets.");
//                break;
//            }
//
//            System.out.println(attacker.get_Type().get_Name() +
//                    " at (" + attacker.get_Position().get_x() + "," +
//                    attacker.get_Position().get_y() + ")" +
//                    " targets " +
//                    target.get_Type().get_Name());
//
//            if(battle.can_attack(attacker,target)){
//
//                int before = target.get_Currenthealth();
//
//                battle.perform_attack(attacker,target);
//
//                int after = target.get_Currenthealth();
//
//                int damage = before-after;
//
//                System.out.println("Damage dealt: " + damage);
//                System.out.println(target.get_Type().get_Name() +
//                        " HP: " + after);
//
//                if(after<=0){
//                    System.out.println(
//                            attacker.get_Type().get_Name() +
//                            " has slain " +
//                            target.get_Type().get_Name() + "!"
//                    );
//                }
//
//            } else {
//
//                moveToward(game,attacker,target);
//
//                System.out.println(
//                        attacker.get_Type().get_Name() +
//                        " moves to (" +
//                        attacker.get_Position().get_x() + "," +
//                        attacker.get_Position().get_y() + ")"
//                );
//            }
//
//            printGrid(game);
//
//            turn++;
//        }
//
//        System.out.println("\nBattle finished.");
//    }
//
//    //------------------------------------------------
//    // FIND TARGET
//    //------------------------------------------------
//
//    static Unit findTarget(GameManager game,Unit attacker){
//
//        List<Unit> list = new ArrayList<>();
//
//        for(Unit u : game.get_Turnmanager().get_units()){
//
//            if(u != attacker && u.get_Currenthealth()>0)
//                list.add(u);
//        }
//
//        if(list.isEmpty())
//            return null;
//
//        return list.get(rand.nextInt(list.size()));
//    }
//
//    //------------------------------------------------
//    // MOVE TOWARD
//    //------------------------------------------------
//
//    static void moveToward(GameManager game,Unit unit,Unit target){
//
//        Position c = unit.get_Position();
//        Position e = target.get_Position();
//
//        int nx = c.get_x();
//        int ny = c.get_y();
//
//        if(e.get_x() > c.get_x()) nx++;
//        else if(e.get_x() < c.get_x()) nx--;
//
//        if(e.get_y() > c.get_y()) ny++;
//        else if(e.get_y() < c.get_y()) ny--;
//
//        game.get_Grid().move_unit(unit,new Position(nx,ny));
//    }
//}