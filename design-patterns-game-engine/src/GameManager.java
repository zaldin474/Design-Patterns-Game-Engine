import java.util.*;
public class GameManager {
	
	private static volatile GameManager instance; //volatile mean each access is from main memory(can't be cached) reduces race-conditions 
	
	//attributes of the instance
	private Grid grid;
	private List<Unit> units;
	 
	private TurnManager turnmanager;
	private BattleSystem battlesystem;

	private PrototypeRegistry protoReg;
	private UnitFactory unitfactory;
	
	// constructor to build an object built on this class and has the attributes

	
	private GameManager( Grid grid, List<Unit> units, TurnManager turnmanager, BattleSystem battlesystem, PrototypeRegistry protoReg, UnitFactory unitfactory) { //it is private because we want it to be accessed only using the public static method get_instance() 
	this.battlesystem =battlesystem;
	this.grid = grid;
	this.turnmanager = turnmanager;
	this.protoReg =protoReg;
	this.unitfactory = unitfactory;
	this.units = units;
	
	}
	
	public static void initialize(Grid grid,
            List<Unit> units,
            TurnManager turnmanager,
            BattleSystem battlesystem,
            PrototypeRegistry protoReg,
            UnitFactory unitfactory) {

if(instance == null) {
instance = new GameManager(grid, units, turnmanager, battlesystem, protoReg, unitfactory);
}

}
	
	
	public static GameManager get_instance() {

	    if(instance == null){
	        throw new IllegalStateException("GameManager not initialized!");
	    }

	    return instance;
	}
//	
//	public static GameManager get_instance() { //the singleton implementation method
//		
//		GameManager local_Instance = instance; //basically reduces memory access for "instance" from 2 times to one only
//
//		if (local_Instance == null) { // "this limits synchronization to the rare case of making a new instance"
//			synchronized (GameManager.class) { // to make it multi-thread friendly 
//				
//				    local_Instance = instance;
//				if (local_Instance == null) {
//					instance = local_Instance = new GameManager(); 
//				}
//			}
//		}
//		return local_Instance;
//	}

	public void initializ_Grid(int width,int height) {
		grid = new Grid(width,height);
		
	}


	public void add_unit(Unit unit) {
		units.add(unit);
		turnmanager.add_unit(unit);
	}
	
	public Grid get_Grid() {
		return grid;
	}
	public TurnManager get_Turnmanager() {
		return turnmanager;
	}
	public BattleSystem get_Battlesystem() {
		return battlesystem;
	}
	public PrototypeRegistry get_Prototyperegistry() {
		return protoReg;
	}
	public UnitFactory get_Unitfactory() {
		return unitfactory;
	}
	
	

	public void run_game_loop(int turns){

	    for(int i = 0; i < turns; i++){

	        Unit attacker = turnmanager.next_turn();

	        if(attacker == null){
	            return;
	        }

	        for(Unit target : turnmanager.get_units()){

	            if(target != attacker){

	                if(battlesystem.can_attack(attacker,target)){

	                    battlesystem.perform_attack(attacker,target);
	                    break;
	                }

	            }

	        }

	    }
	}
}

