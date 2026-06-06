import java.util.*;
//from chatgpt
public class TurnManager {

	private List<Unit> units = new ArrayList<>();
	private int currentindex = 0;

	public void add_unit(Unit unit) {
		units.add(unit);
	}
	
	public List<Unit> get_units() {
	    return units;
	}
	public void sortunitsby_speed() {
		
		//units.sort(Comparator.comparingInt(Unit::get_AtkSpeed).reversed()); //doesnt work because units dont directly store atkspeed
		units.sort(Comparator.comparingInt(unit -> ((Unit) unit).get_Type().get_Attackspeed()).reversed());
	}
	
	
	public Unit next_turn() { //creates a circular turn order

	    if(units.isEmpty()){
	        return null;
	    }

	    Unit current = units.get(currentindex);

	    currentindex = (currentindex + 1) % units.size();

	    return current;
	}
	
}

