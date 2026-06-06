// the unit object
public class Unit implements Cloneable {	
	private String name;
	private int currenthealth;
	private int stamina;
	
	private Position position;
	private UnitType type;
	
	public Unit (String name,int currenthealth, int stamina, Position position, UnitType type) {
		this.name = name;
		this.currenthealth = currenthealth;
		this.stamina = stamina;
		this.position = position;
		this.type = type;	
	}
	
	public void Attack(Unit target) {
		if (target == null){
			return;
		}
		int damage = type.get_Attackdamage();
		target.TakeDamage(damage);
	}
	
	public void TakeDamage(int damage) {
//		currenthealth = get_Currenthealth() - damage;
		currenthealth -= damage;

		if(currenthealth < 0)
		    currenthealth = 0;
		}
	
	public void move(Position newPosition) {
		this.position = newPosition;
		}
	
	public Position get_Position() {
		return position;
	}
	public UnitType get_Type() {
		return type;
	}
	public int get_AtkSpeed() {
		return type.get_Attackspeed();
	}

	
//	public Unit clone() {
//		try { 
//			return (Unit) super.clone(); // we used casting unit cuz it returns type object not unit (its why super is used)
//		}catch (CloneNotSupportedException e) {
//			return null;
//				}
//	}
	@Override
	public Unit clone() {
	    try {
	        Unit copy = (Unit) super.clone();

	        copy.position = new Position(0,0); // reset spawn position

	        return copy;

	    } catch (CloneNotSupportedException e) {
	        return null;
	    }
	}

	public int get_Currenthealth() {
		return currenthealth;
	}
	
}
