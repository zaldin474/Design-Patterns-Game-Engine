//source: https://www.youtube.com/watch?v=DcFhITC9v0E&list=LL&index=2
// clone orchestrator(manager)
//stores frequently accessed prototypes (centralized place) it will be implemented with a factory class
import java.util.*;
public class PrototypeRegistry {
	
	private Map<String , Unit> prototypes = new HashMap<>(); 
	
	public PrototypeRegistry() {
	    prototypes = new HashMap<>();
	}
	
	public void register_Prototype (String name, Unit unit) { // allows adding templates 
		prototypes.put(name, unit);
		
	}
	
	public Unit get_prototype(String name) { //function is type unit, because unit is the value and name is the key, so it returns value(Unit)
		return prototypes.get(name);
	}
	public Unit clone_Unit(String name) {
	
		Unit u = prototypes.get(name);

		if (u != null) {
			return u.clone();
		}
		
		return null;
	}
	
	
}
